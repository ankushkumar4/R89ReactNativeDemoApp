import React from 'react';
import { SafeAreaView, StatusBar, StyleSheet, Text } from 'react-native';
import BannerTest from './src/BannerTest';

export default function App() {
  return (
    <SafeAreaView style={styles.container}>
      <StatusBar barStyle="dark-content" />
      <Text style={styles.header}>Refinery89 SDK Test App</Text>

      {/* The BannerTest component renders the native banner */}
      <BannerTest />
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'flex-start',
    backgroundColor: '#f5f5f5',
    paddingTop: 40,
  },
  header: {
    fontSize: 18,
    fontWeight: '600',
    marginBottom: 20,
  },
});
