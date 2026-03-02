import React, { useState, useEffect } from 'react';
import { StyleSheet, View, ScrollView } from 'react-native';
import { Provider as PaperProvider, Appbar, FAB } from 'react-native-paper';
import AsyncStorage from '@react-native-async-storage/async-storage';
import PreferencesScreen from './src/screens/PreferencesScreen';
import ScannerScreen from './src/screens/ScannerScreen';
import ResultsScreen from './src/screens/ResultsScreen';

export default function App() {
  const [screen, setScreen] = useState('preferences');
  const [preferences, setPreferences] = useState(null);
  const [scanResult, setScanResult] = useState(null);

  useEffect(() => {
    loadPreferences();
  }, []);

  const loadPreferences = async () => {
    try {
      const saved = await AsyncStorage.getItem('userPreferences');
      if (saved) {
        setPreferences(JSON.parse(saved));
        setScreen('scanner');
      }
    } catch (error) {
      console.error('Error loading preferences:', error);
    }
  };

  const savePreferences = async (prefs) => {
    try {
      await AsyncStorage.setItem('userPreferences', JSON.stringify(prefs));
      setPreferences(prefs);
      setScreen('scanner');
    } catch (error) {
      console.error('Error saving preferences:', error);
    }
  };

  const handleScanComplete = (result) => {
    setScanResult(result);
    setScreen('results');
  };

  return (
    <PaperProvider>
      <View style={styles.container}>
        <Appbar.Header>
          <Appbar.Content title="Food Scanner" />
          {screen !== 'preferences' && (
            <Appbar.Action icon="cog" onPress={() => setScreen('preferences')} />
          )}
        </Appbar.Header>

        {screen === 'preferences' && (
          <PreferencesScreen 
            initialPreferences={preferences}
            onSave={savePreferences}
          />
        )}

        {screen === 'scanner' && (
          <ScannerScreen 
            preferences={preferences}
            onScanComplete={handleScanComplete}
          />
        )}

        {screen === 'results' && (
          <ResultsScreen 
            result={scanResult}
            preferences={preferences}
            onBackToScanner={() => setScreen('scanner')}
          />
        )}
      </View>
    </PaperProvider>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#fff',
  },
});
