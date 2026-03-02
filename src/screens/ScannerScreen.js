import React, { useState } from 'react';
import { StyleSheet, View, Image, Alert } from 'react-native';
import { Button, Text, ActivityIndicator } from 'react-native-paper';
import * as ImagePicker from 'expo-image-picker';
import { analyzeImage } from '../services/aiService';

export default function ScannerScreen({ preferences, onScanComplete }) {
  const [image, setImage] = useState(null);
  const [loading, setLoading] = useState(false);

  const requestPermissions = async () => {
    const { status } = await ImagePicker.requestCameraPermissionsAsync();
    if (status !== 'granted') {
      Alert.alert('Permission needed', 'Camera permission is required to scan food packages.');
      return false;
    }
    return true;
  };

  const takePhoto = async () => {
    const hasPermission = await requestPermissions();
    if (!hasPermission) return;

    const result = await ImagePicker.launchCameraAsync({
      mediaTypes: ImagePicker.MediaTypeOptions.Images,
      quality: 0.8,
      base64: true,
    });

    if (!result.canceled) {
      setImage(result.assets[0]);
      analyzePhoto(result.assets[0]);
    }
  };

  const pickImage = async () => {
    const result = await ImagePicker.launchImageLibraryAsync({
      mediaTypes: ImagePicker.MediaTypeOptions.Images,
      quality: 0.8,
      base64: true,
    });

    if (!result.canceled) {
      setImage(result.assets[0]);
      analyzePhoto(result.assets[0]);
    }
  };

  const analyzePhoto = async (imageData) => {
    setLoading(true);
    try {
      const result = await analyzeImage(imageData, preferences);
      onScanComplete(result);
    } catch (error) {
      Alert.alert('Error', 'Failed to analyze image. Please try again.');
      console.error(error);
    } finally {
      setLoading(false);
      setImage(null); // Clear image after analysis
    }
  };

  return (
    <View style={styles.container}>
      {image && (
        <Image source={{ uri: image.uri }} style={styles.preview} />
      )}

      {loading ? (
        <View style={styles.loadingContainer}>
          <ActivityIndicator size="large" />
          <Text style={styles.loadingText}>Analyzing image...</Text>
          <Text style={styles.loadingSubtext}>Reading text from package</Text>
        </View>
      ) : (
        <View style={styles.buttonContainer}>
          <Button 
            mode="contained" 
            icon="camera" 
            onPress={takePhoto}
            style={styles.button}
          >
            Take Photo
          </Button>
          <Button 
            mode="outlined" 
            icon="image" 
            onPress={pickImage}
            style={styles.button}
          >
            Choose from Gallery
          </Button>
        </View>
      )}

      <Text variant="bodyMedium" style={styles.instructions}>
        Take a clear photo of the food package ingredients list or nutrition label.
      </Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: 16,
    justifyContent: 'center',
  },
  preview: {
    width: '100%',
    height: 300,
    borderRadius: 8,
    marginBottom: 20,
  },
  buttonContainer: {
    gap: 12,
  },
  button: {
    marginVertical: 6,
  },
  loadingContainer: {
    alignItems: 'center',
    padding: 32,
  },
  loadingText: {
    marginTop: 16,
    fontSize: 16,
  },
  loadingSubtext: {
    marginTop: 8,
    fontSize: 14,
    color: '#666',
  },
  instructions: {
    textAlign: 'center',
    marginTop: 24,
    color: '#666',
  },
});
