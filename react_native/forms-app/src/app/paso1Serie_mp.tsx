// app/index.tsx — añade esto debajo de los estilos
import { FlatList, SafeAreaView, StyleSheet, Text } from 'react-native'
import { Paso1SerieMotocicleta_mp } from './paso1SerieServidor_mp'


export type Motocicleta_mp = {
  id: string
  modelo: string
  placa: string
}

const MOTOCICLETAS_MP: Motocicleta_mp[] = [
  { id: '1', modelo: 'Yamaha MT-09', placa: 'UIO-0909' },
  { id: '2', modelo: 'Yamaha MT-07', placa: 'UIO-0707' },
  { id: '3', modelo: 'Kawasaki Z900', placa: 'PCH-9000' },
]

export function Paso1Serie_mp() {
  return (
    <SafeAreaView style={styles1_mp.contenedor}>
      <Text style={styles1_mp.titulo}>Inventario de Motocicletas</Text>
      <FlatList<Motocicleta_mp>
        data={MOTOCICLETAS_MP}
        keyExtractor={(item) => item.id}
        renderItem={({ item }) => <Paso1SerieMotocicleta_mp motocicleta={item} />}
      />
    </SafeAreaView>
  )
}

const styles1_mp = StyleSheet.create({
  contenedor: { flex: 1, backgroundColor: '#f0f4f8' },
  titulo: {
    fontSize: 20,
    fontWeight: '700',
    padding: 16,
    backgroundColor: '#1565c0',
    color: '#fff',
  },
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