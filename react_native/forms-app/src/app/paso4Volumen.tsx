import { ComponentRef, useRef, useState } from 'react'
import { SafeAreaView, StyleSheet, TextInput, View, Text } from 'react-native'

export function Paso4Volumen() {
  const [base, setBase] = useState('')
  const [altura, setAltura] = useState('')
  const [profundidad, setProfundidad] = useState('')

  const refAltura = useRef<ComponentRef<typeof TextInput>>(null)
  const refProfundidad = useRef<ComponentRef<typeof TextInput>>(null)

  const volumen = (Number(base) || 0) * (Number(altura) || 0) * (Number(profundidad) || 0)

  return (
    <SafeAreaView style={styles4.contenedor}>
      <Text style={styles4.titulo}>Calcular Volumen</Text>

      {/* Base */}
      <Text style={styles4.etiqueta}>Base</Text>
      <TextInput
        style={styles4.campo}
        value={base}
        onChangeText={setBase}
        placeholder="ej. 10"
        keyboardType="numeric"
        returnKeyType="next"
        onSubmitEditing={() => refAltura.current?.focus()}
      />

      {/* Altura */}
      <Text style={styles4.etiqueta}>Altura</Text>
      <TextInput
        ref={refAltura}
        style={styles4.campo}
        value={altura}
        onChangeText={setAltura}
        placeholder="ej. 5"
        keyboardType="numeric"
        returnKeyType="next"
        onSubmitEditing={() => refProfundidad.current?.focus()}
      />

      {/* Profundidad */}
      <Text style={styles4.etiqueta}>Profundidad</Text>
      <TextInput
        ref={refProfundidad}
        style={styles4.campo}
        value={profundidad}
        onChangeText={setProfundidad}
        placeholder="ej. 2"
        keyboardType="numeric"
        returnKeyType="done"
      />

      {/* Vista previa */}
      <View style={styles4.preview}>
        <Text style={styles4.previewTexto}>
          Volumen: {volumen}
        </Text>
      </View>
    </SafeAreaView>
  )
}

const styles4 = StyleSheet.create({
  contenedor: { flex: 1, backgroundColor: '#f0f4f8', padding: 16 },
  titulo: { fontSize: 18, fontWeight: '700', color: '#1565c0', marginBottom: 20 },
  etiqueta: { fontSize: 13, fontWeight: '600', color: '#444', marginBottom: 4 },
  campo: {
    backgroundColor: '#fff',
    borderWidth: 1,
    borderColor: '#cfd8dc',
    borderRadius: 8,
    paddingHorizontal: 12,
    paddingVertical: 10,
    fontSize: 15,
    marginBottom: 14,
    color: '#1a1a1a',
  },
  preview: {
    marginTop: 8,
    backgroundColor: '#1a1a2e',
    borderRadius: 8,
    padding: 12,
  },
  previewTexto: {
    fontFamily: 'monospace',
    fontSize: 15,
    color: '#a8ff78',
  },
})