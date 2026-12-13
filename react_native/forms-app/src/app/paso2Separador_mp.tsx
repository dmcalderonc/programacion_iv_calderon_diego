import { StyleSheet, View } from 'react-native'

export function Paso2SeparadorMp() {
  return <View style={styles2_mp.separador} />
}

const styles2_mp = StyleSheet.create({
  separador: {
    height: 1,
    backgroundColor: '#e0e0e0',
    marginHorizontal: 12,
  },
})