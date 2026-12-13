// app/index.tsx o paso3_mp.tsx
import { SafeAreaView, SectionList, StyleSheet, View, Text } from 'react-native'
import { Paso3EncabezadoSeccionMp } from './paso3EncabezadoSeccion_mp'
import { Paso1FilaMotocicleta_mp } from './paso1FilaServidor_mp' // Asegúrate de que esta ruta coincida
import { Motocicleta_mp } from './paso1_mp' // Asegúrate de importar el tipo correcto

type SeccionConcesionario = {
  title: string
  region: string
  data: Motocicleta_mp[]
}

const SECCIONES_MP: SeccionConcesionario[] = [
  {
    title: 'Sucursal Quito (Norte)',
    region: 'UIO-NORTE',
    data: [
      { id: 'm1', modelo: 'Yamaha MT-09',    placa: 'UIO-0909', activa: true  },
      { id: 'm2', modelo: 'Yamaha MT-07',    placa: 'UIO-0707', activa: true  },
      { id: 'm3', modelo: 'Kawasaki Z900',   placa: 'PCH-9000', activa: true  },
    ],
  },
  {
    title: 'Sucursal Guayaquil (Centro)',
    region: 'GYE-CENTRO',
    data: [
      { id: 'm4', modelo: 'Honda CB650R',    placa: 'GYE-6500', activa: true  },
      { id: 'm5', modelo: 'BMW S1000RR',     placa: 'GYE-1000', activa: false },
    ],
  },
  {
    title: 'Sucursal Cuenca (Sur)',
    region: 'CUE-SUR',
    data: [
      { id: 'm6', modelo: 'Ducati Monster',     placa: 'CUE-1200', activa: true  },
      { id: 'm7', modelo: 'Triumph Street 765', placa: 'UIO-0765', activa: false },
      { id: 'm8', modelo: 'Suzuki GSX-S750',    placa: 'AMB-0750', activa: true },
    ],
  },
]

export function Paso3Mp() {
  return (
    <SafeAreaView style={styles3_mp.contenedor}>
      <Text style={styles3_mp.tituloPantalla}>Red de Sucursales</Text>
      <SectionList<Motocicleta_mp, SeccionConcesionario>
        sections={SECCIONES_MP}
        keyExtractor={(item) => item.id}
        renderItem={({ item }) => <Paso1FilaMotocicleta_mp motocicleta={item} />}
        renderSectionHeader={({ section }) => (
          <Paso3EncabezadoSeccionMp titulo={section.title} region={section.region} />
        )}
        stickySectionHeadersEnabled
        ItemSeparatorComponent={() => (
          <View style={{ height: 1, backgroundColor: '#e0e0e0', marginHorizontal: 12 }} />
        )}
        contentContainerStyle={{ paddingBottom: 24 }}
      />
    </SafeAreaView>
  )
}

const styles3_mp = StyleSheet.create({
  contenedor: { flex: 1, backgroundColor: '#f0f4f8' },
  tituloPantalla: {
    fontSize: 20,
    fontWeight: '700',
    padding: 16,
    backgroundColor: '#1565c0',
    color: '#fff',
  },
})