
import { FlatList, SafeAreaView, StyleSheet, Text, View } from 'react-native'
import { Paso1FilaMotocicleta_mp } from './paso1FilaServidor_mp'

export type Motocicleta_mp = {
  id: string
  modelo: string
  placa: string
  activa: boolean
}


export const MOTOCICLETAS_MP: Motocicleta_mp[] = [
  { id: '1', modelo: 'Yamaha MT-09',       placa: 'UIO-0909', activa: true  },
  { id: '2', modelo: 'Yamaha MT-07',       placa: 'UIO-0707', activa: true  },
  { id: '3', modelo: 'Kawasaki Z900',      placa: 'PCH-9000', activa: true  },
  { id: '4', modelo: 'Honda CB650R',       placa: 'GYE-6500', activa: false },
  { id: '5', modelo: 'Ducati Monster',     placa: 'CUE-1200', activa: true  },
  { id: '6', modelo: 'Triumph Street 765', placa: 'UIO-0765', activa: false },
  { id: '7', modelo: 'Suzuki GSX-S750',    placa: 'AMB-0750', activa: true  },
  { id: '8', modelo: 'KTM Duke 890',       placa: 'UIO-0890', activa: true  },
]

// 2. La FUNCIÓN (el componente) es la que debe llamarse Paso1Mp
export function Paso1Mp() {
  return (
    <SafeAreaView style={styles1_mp.contenedor}>
      <Text style={styles1_mp.titulo}>Inventario de Motocicletas</Text>
      <FlatList<Motocicleta_mp>
        data={MOTOCICLETAS_MP}
        keyExtractor={(item) => item.id}
        renderItem={({ item }) => <Paso1FilaMotocicleta_mp motocicleta={item} />}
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