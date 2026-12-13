import { StyleSheet, ActivityIndicator, SafeAreaView, FlatList, Text } from 'react-native'
import { useState, useCallback } from 'react'
// Asegúrate de que las rutas coincidan con los nombres de tus archivos
import { Motocicleta_mp, MOTOCICLETAS_MP } from './paso1_mp' 
import { Paso2SeparadorMp } from './paso2Separador_mp'
import { Paso2ListaVaciaMp } from './paso2ListaVacia_mp'
import { Paso1FilaMotocicleta_mp } from './paso1FilaServidor_mp'

// Simula una página extra de motocicletas (llegará del backend)
const PAGINA_2_MP: Motocicleta_mp[] = [
  { id: '9',  modelo: 'Honda CBR1000RR', placa: 'UIO-1000', activa: true  },
  { id: '10', modelo: 'BMW S1000RR',     placa: 'GYE-1000', activa: false },
]

export function Paso2Mp() {
  const [datos, setDatos] = useState<Motocicleta_mp[]>(MOTOCICLETAS_MP)
  const [refrescando, setRefrescando] = useState(false)
  const [cargandoMas, setCargandoMas] = useState(false)
  const [paginaActual, setPaginaActual] = useState(1)

  const onRefresh = useCallback(() => {
    setRefrescando(true)
    // Simula llamada a la API (1 segundo)
    setTimeout(() => {
      setDatos(MOTOCICLETAS_MP) // restaura la lista original
      setPaginaActual(1)
      setRefrescando(false)
    }, 1000)
  }, [])

  const onEndReached = useCallback(() => {
    if (cargandoMas || paginaActual >= 2) return
    setCargandoMas(true)
    setTimeout(() => {
      setDatos((prev) => [...prev, ...PAGINA_2_MP])
      setPaginaActual(2)
      setCargandoMas(false)
    }, 800)
  }, [cargandoMas, paginaActual])

  return (
    <SafeAreaView style={styles2_mp.contenedor}>
      <Text style={styles2_mp.titulo}>Motocicletas · p.{paginaActual}</Text>
      <FlatList<Motocicleta_mp>
        data={datos}
        keyExtractor={(item) => item.id}
        renderItem={({ item }) => <Paso1FilaMotocicleta_mp motocicleta={item} />}
        ItemSeparatorComponent={Paso2SeparadorMp}
        ListEmptyComponent={<Paso2ListaVaciaMp />}
        refreshing={refrescando}
        onRefresh={onRefresh}
        onEndReached={onEndReached}
        onEndReachedThreshold={0.3}
        ListFooterComponent={
          cargandoMas ? (
            <ActivityIndicator style={{ margin: 16 }} color="#1565c0" />
          ) : null
        }
      />
    </SafeAreaView>
  )
}

const styles2_mp = StyleSheet.create({
  contenedor: { flex: 1, backgroundColor: '#f0f4f8' },
  titulo: {
    fontSize: 20,
    fontWeight: '700',
    padding: 16,
    backgroundColor: '#1565c0',
    color: '#fff',
  },
})