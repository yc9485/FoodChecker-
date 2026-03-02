import React from 'react';
import { StyleSheet, View, ScrollView } from 'react-native';
import { Button, Text, Card, Chip } from 'react-native-paper';

export default function ResultsScreen({ result, preferences, onBackToScanner }) {
  const { warnings, safe, ingredients, additives } = result;

  return (
    <ScrollView style={styles.container}>
      <Card style={styles.card}>
        <Card.Content>
          <Text variant="headlineSmall" style={styles.title}>
            {warnings.length > 0 ? '⚠️ Warnings Found' : '✅ Safe to Consume'}
          </Text>

          {warnings.length > 0 && (
            <View style={styles.section}>
              <Text variant="titleMedium" style={styles.sectionTitle}>Concerns:</Text>
              {warnings.map((warning, index) => (
                <Chip 
                  key={index} 
                  mode="flat" 
                  style={styles.warningChip}
                  textStyle={styles.warningText}
                >
                  {warning}
                </Chip>
              ))}
            </View>
          )}

          {ingredients.length > 0 && (
            <View style={styles.section}>
              <Text variant="titleMedium" style={styles.sectionTitle}>Detected Ingredients:</Text>
              <Text style={styles.text}>{ingredients.join(', ')}</Text>
            </View>
          )}

          {additives.length > 0 && (
            <View style={styles.section}>
              <Text variant="titleMedium" style={styles.sectionTitle}>Additives Found:</Text>
              {additives.map((additive, index) => (
                <Text key={index} style={styles.text}>• {additive}</Text>
              ))}
            </View>
          )}

          {safe && warnings.length === 0 && (
            <Text style={styles.safeText}>
              This product appears safe based on your preferences.
            </Text>
          )}
        </Card.Content>
      </Card>

      <Button 
        mode="contained" 
        onPress={onBackToScanner}
        style={styles.button}
      >
        Scan Another Product
      </Button>
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: 16,
  },
  card: {
    marginBottom: 16,
  },
  title: {
    marginBottom: 16,
    fontWeight: 'bold',
  },
  section: {
    marginTop: 16,
  },
  sectionTitle: {
    marginBottom: 8,
    fontWeight: 'bold',
  },
  text: {
    marginVertical: 4,
    fontSize: 14,
  },
  warningChip: {
    marginVertical: 4,
    backgroundColor: '#ffebee',
  },
  warningText: {
    color: '#c62828',
  },
  safeText: {
    marginTop: 16,
    color: '#2e7d32',
    fontSize: 16,
  },
  button: {
    marginVertical: 16,
  },
});
