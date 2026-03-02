import React, { useState } from 'react';
import { StyleSheet, View, ScrollView } from 'react-native';
import { Button, Checkbox, Text, Divider } from 'react-native-paper';

export default function PreferencesScreen({ initialPreferences, onSave }) {
  const [preferences, setPreferences] = useState(initialPreferences || {
    glutenFree: false,
    lactoseFree: false,
    vegan: false,
    allergens: [],
    avoidAdditives: []
  });

  const allergensList = [
    'Peanuts', 'Tree Nuts', 'Milk', 'Eggs', 'Fish', 
    'Shellfish', 'Soy', 'Wheat', 'Sesame'
  ];

  const additivesList = [
    'MSG (E621)', 'Artificial Colors', 'Sulfites', 
    'Nitrates/Nitrites', 'BHA/BHT', 'Aspartame'
  ];

  const toggleAllergen = (allergen) => {
    setPreferences(prev => ({
      ...prev,
      allergens: prev.allergens.includes(allergen)
        ? prev.allergens.filter(a => a !== allergen)
        : [...prev.allergens, allergen]
    }));
  };

  const toggleAdditive = (additive) => {
    setPreferences(prev => ({
      ...prev,
      avoidAdditives: prev.avoidAdditives.includes(additive)
        ? prev.avoidAdditives.filter(a => a !== additive)
        : [...prev.avoidAdditives, additive]
    }));
  };

  return (
    <ScrollView style={styles.container}>
      <Text variant="headlineSmall" style={styles.section}>Dietary Preferences</Text>
      
      <View style={styles.checkboxRow}>
        <Checkbox
          status={preferences.glutenFree ? 'checked' : 'unchecked'}
          onPress={() => setPreferences(prev => ({ ...prev, glutenFree: !prev.glutenFree }))}
        />
        <Text style={styles.label}>Gluten Free</Text>
      </View>

      <View style={styles.checkboxRow}>
        <Checkbox
          status={preferences.lactoseFree ? 'checked' : 'unchecked'}
          onPress={() => setPreferences(prev => ({ ...prev, lactoseFree: !prev.lactoseFree }))}
        />
        <Text style={styles.label}>Lactose Free</Text>
      </View>

      <View style={styles.checkboxRow}>
        <Checkbox
          status={preferences.vegan ? 'checked' : 'unchecked'}
          onPress={() => setPreferences(prev => ({ ...prev, vegan: !prev.vegan }))}
        />
        <Text style={styles.label}>Vegan</Text>
      </View>

      <Divider style={styles.divider} />

      <Text variant="headlineSmall" style={styles.section}>Allergens to Avoid</Text>
      {allergensList.map(allergen => (
        <View key={allergen} style={styles.checkboxRow}>
          <Checkbox
            status={preferences.allergens.includes(allergen) ? 'checked' : 'unchecked'}
            onPress={() => toggleAllergen(allergen)}
          />
          <Text style={styles.label}>{allergen}</Text>
        </View>
      ))}

      <Divider style={styles.divider} />

      <Text variant="headlineSmall" style={styles.section}>Additives to Avoid</Text>
      {additivesList.map(additive => (
        <View key={additive} style={styles.checkboxRow}>
          <Checkbox
            status={preferences.avoidAdditives.includes(additive) ? 'checked' : 'unchecked'}
            onPress={() => toggleAdditive(additive)}
          />
          <Text style={styles.label}>{additive}</Text>
        </View>
      ))}

      <Button 
        mode="contained" 
        onPress={() => onSave(preferences)}
        style={styles.saveButton}
      >
        Save Preferences
      </Button>
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: 16,
  },
  section: {
    marginTop: 16,
    marginBottom: 12,
    fontWeight: 'bold',
  },
  checkboxRow: {
    flexDirection: 'row',
    alignItems: 'center',
    marginVertical: 4,
  },
  label: {
    fontSize: 16,
    marginLeft: 8,
  },
  divider: {
    marginVertical: 16,
  },
  saveButton: {
    marginVertical: 24,
  },
});
