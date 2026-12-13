import { StyleSheet, View, Text } from 'react-native'

export function Paso3EncabezadoSeccionMp({ titulo, region }: { titulo: string; region: string }) {
  return (
    <View style={styles3_mp.encabezado}>
      <Text style={styles3_mp.encabezadoTitulo}>{titulo}</Text>
      <Text style={styles3_mp.encabezadoRegion}>{region}</Text>
    </View>
  )
}

const styles3_mp = StyleSheet.create({
  encabezado: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    backgroundColor: '#e3f2fd',
    paddingHorizontal: 16,
    paddingVertical: 8,
    borderLeftWidth: 3,
    borderLeftColor: '#1565c0',
  },
  encabezadoTitulo: { fontSize: 13, fontWeight: '700', color: '#0d47a1' },
  encabezadoRegion: { fontSize: 11, color: '#546e7a', fontFamily: 'monospace' },
})