import {requireNativeComponent, StyleSheet, View, ViewStyle} from 'react-native';

type MyContainerProps = {
  style?: ViewStyle;
  loadAdView?: boolean;
};

const BannerView = requireNativeComponent<MyContainerProps>('BannerView');

export default function BannerTest() {
  return (
    <View style={styles.container}>
      <BannerView style={{ width: 320, height: 50, backgroundColor: '#ccc' }} loadAdView={true} />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {flex: 1, alignItems: 'center', justifyContent: 'center'},
});
