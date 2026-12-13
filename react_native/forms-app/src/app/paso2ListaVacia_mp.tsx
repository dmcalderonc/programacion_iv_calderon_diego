import { StyleSheet, View, Text } from 'react-native'

export function Paso2ListaVaciaMp() {
  return (
    <View style={styles2_mp.vacio}>
      <Text style={styles2_mp.vacioTexto}>Sin motocicletas registradas</Text>
      <Text style={styles2_mp.vacioSub}>Agrega una con el botón +</Text>
    </View>
  )
}

const styles2_mp = StyleSheet.create({
  vacio: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    padding: 40,
  },
  vacioTexto: { fontSize: 16, fontWeight: '600', color: '#555' },
  vacioSub: { fontSize: 13, color: '#999', marginTop: 6 },
})