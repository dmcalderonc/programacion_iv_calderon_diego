import { StyleSheet, Text, View } from 'react-native'
import { Motocicleta_mp } from './paso1Serie_mp'


export function Paso1FilaMotocicleta_mp({ motocicleta }: { motocicleta: Motocicleta_mp }) {
  return (
    <View style={styles1_mp.fila}>
      <View style={styles1_mp.info}>
        <Text style={styles1_mp.modelo}>{motocicleta.modelo}</Text>
        <Text style={styles1_mp.placa}>{motocicleta.placa}</Text>
      </View>
      <View
        style={[
          styles1_mp.estado,
          motocicleta.activa ? styles1_mp.estadoActivo : styles1_mp.estadoInactivo,
        ]}
      >
        <Text style={styles1_mp.textoEstado}>
          {motocicleta.activa ? 'ACTIVA' : 'EN TALLER'}
        </Text>
      </View>
    </View>
  )
}

const styles1_mp = StyleSheet.create({
  fila: {
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: '#fff',
    marginHorizontal: 12,
    marginTop: 8,
    borderRadius: 8,
    padding: 12,
  },
  info: { flex: 1 },
  modelo: { fontSize: 15, fontWeight: '600', color: '#1a1a1a' },
  placa: { fontSize: 12, color: '#666', marginTop: 2 },
  estado: {
    borderRadius: 4,
    paddingVertical: 4,
    paddingHorizontal: 8,
  },
  estadoActivo: { backgroundColor: '#e8f5e9' },
  estadoInactivo: { backgroundColor: '#ffebee' },
  textoEstado: { fontSize: 11, fontWeight: '700' },
})