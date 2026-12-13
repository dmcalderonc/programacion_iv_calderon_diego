import { ComponentRef, useRef, useState } from 'react'
import { Pressable, SafeAreaView, StyleSheet, TextInput, View, Text } from 'react-native'

export function Paso4Mp() {
  const [modelo, setModelo] = useState('')
  const [placa, setPlaca] = useState('')
  const [cilindraje, setCilindraje] = useState('')
  const [codigoLlave, setCodigoLlave] = useState('')
  const [mostrarCodigo, setMostrarCodigo] = useState(false)

  const refPlaca = useRef<ComponentRef<typeof TextInput>>(null)
  const refCilindraje = useRef<ComponentRef<typeof TextInput>>(null)
  const refCodigo = useRef<ComponentRef<typeof TextInput>>(null)

  return (
    <SafeAreaView style={styles4_mp.contenedor}>
      <Text style={styles4_mp.titulo}>Configurar Motocicleta</Text>

      {/* Modelo de la Moto */}
      <Text style={styles4_mp.etiqueta}>Modelo</Text>
      <TextInput
        style={styles4_mp.campo}
        value={modelo}
        onChangeText={setModelo}
        placeholder="ej. Yamaha MT-09"
        autoCapitalize="words"
        autoCorrect={false}
        returnKeyType="next"
        onSubmitEditing={() => refPlaca.current?.focus()}
      />

      {/* Placa */}
      <Text style={styles4_mp.etiqueta}>Placa</Text>
      <TextInput
        ref={refPlaca}
        style={styles4_mp.campo}
        value={placa}
        onChangeText={setPlaca}
        placeholder="UIO-0909"
        autoCapitalize="characters"
        returnKeyType="next"
        onSubmitEditing={() => refCilindraje.current?.focus()}
      />

      {/* Cilindraje */}
      <Text style={styles4_mp.etiqueta}>Cilindraje (cc)</Text>
      <TextInput
        ref={refCilindraje}
        style={styles4_mp.campo}
        value={cilindraje}
        onChangeText={setCilindraje}
        placeholder="890"
        keyboardType="number-pad"
        returnKeyType="next"
        onSubmitEditing={() => refCodigo.current?.focus()}
      />

      {/* Código de Seguridad/Llave */}
      <Text style={styles4_mp.etiqueta}>Código de Llave</Text>
      <View style={styles4_mp.campoConIcono}>
        <TextInput
          ref={refCodigo}
          style={[styles4_mp.campo, { flex: 1, marginBottom: 0 }]}
          value={codigoLlave}
          onChangeText={setCodigoLlave}
          placeholder="••••••••"
          secureTextEntry={!mostrarCodigo}
          returnKeyType="done"
          autoCapitalize="none"
        />
        <Pressable
          onPress={() => setMostrarCodigo((v) => !v)}
          style={styles4_mp.togglePass}
        >
          <Text style={styles4_mp.togglePassTexto}>
            {mostrarCodigo ? 'Ocultar' : 'Ver'}
          </Text>
        </Pressable>
      </View>

      {/* Vista previa */}
      <View style={styles4_mp.preview}>
        <Text style={styles4_mp.previewTexto}>
          [SYS] {modelo || '<modelo>'} | {placa || '<placa>'} | {cilindraje ? `${cilindraje}cc` : '<cc>'}
        </Text>
      </View>
    </SafeAreaView>
  )
}

const styles4_mp = StyleSheet.create({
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
  campoConIcono: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 8,
    marginBottom: 14,
  },
  togglePass: {
    paddingHorizontal: 12,
    paddingVertical: 10,
    backgroundColor: '#e3f2fd',
    borderRadius: 8,
  },
  togglePassTexto: { fontSize: 13, color: '#1565c0', fontWeight: '600' },
  preview: {
    marginTop: 8,
    backgroundColor: '#1a1a2e',
    borderRadius: 8,
    padding: 12,
  },
  previewTexto: {
    fontFamily: 'monospace',
    fontSize: 13,
    color: '#a8ff78',
  },
})