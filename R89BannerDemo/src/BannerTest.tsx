import { requireNativeComponent, View, StyleSheet, ViewProps } from 'react-native';

interface BannerViewProps extends ViewProps {
  children?: React.ReactNode;
}

// Native component
const BannerView = requireNativeComponent<BannerViewProps>('BannerView');

export default function BannerTest() {
  return (
    <BannerView style={styles.banner}  />
  );
}

const styles = StyleSheet.create({
  adWrapper: {
    height: 50,
    width: 320,
  },
  banner: {
    height: 50,
    width: 320,
  },
});
