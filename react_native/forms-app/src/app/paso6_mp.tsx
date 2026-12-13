import { useState } from 'react'
import { Alert, KeyboardAvoidingView, Platform, Pressable, SafeAreaView, ScrollView, StyleSheet, Text, TextInput, View } from 'react-native'

export function Paso6Mp() {
  const [modelo, setModelo] = useState('')
  const [placa, setPlaca] = useState('')
  const [kilometraje, setKilometraje] = useState('')
  const [notas, setNotas] = useState('')
  const [error, setError] = useState<string | null>(null)

  function onAgregar() {
    if (!modelo.trim() || !placa.trim() || !kilometraje.trim()) {
      setError('Completa todos los campos obligatorios antes de continuar')
      return
    }
    setError(null)
    Alert.alert('Registro Listo', `${modelo} · Placa: ${placa}\nKm: ${kilometraje}\nNotas: ${notas || 'Sin notas'}`)
  }

  return (
    <KeyboardAvoidingView
      style={styles6_mp.raiz}
      behavior={Platform.select({ ios: 'padding', android: 'height' })}
      keyboardVerticalOffset={Platform.select({ ios: 0, android: 24 })}
    >
      <SafeAreaView style={{ flex: 1 }}>
        {/* Cabecera fija */}
        <View style={styles6_mp.cabecera}>
          <Text style={styles6_mp.cabeceraTitulo}>Registrar Mantenimiento</Text>
          <Text style={styles6_mp.cabeceraPlataforma}>
            {Platform.OS === 'ios' ? 'iOS · padding mode' : 'Android · height mode'}
          </Text>
        </View>

        {/* Cuerpo con scroll — los campos inferiores no quedan tapados */}
        <ScrollView
          contentContainerStyle={styles6_mp.cuerpo}
          keyboardShouldPersistTaps="handled"
        >
          <Text style={styles6_mp.etiquetaCampo}>Modelo de Motocicleta</Text>
          <TextInput
            style={styles6_mp.campo}
            value={modelo}
            onChangeText={setModelo}
            placeholder="Yamaha MT-09"
            autoCapitalize="words"
            autoCorrect={false}
          />

          <Text style={styles6_mp.etiquetaCampo}>Placa</Text>
          <TextInput
            style={styles6_mp.campo}
            value={placa}
            onChangeText={setPlaca}
            placeholder="UIO-0909"
            autoCapitalize="characters"
          />

          <Text style={styles6_mp.etiquetaCampo}>Kilometraje Actual</Text>
          <TextInput
            style={styles6_mp.campo}
            value={kilometraje}
            onChangeText={setKilometraje}
            placeholder="15000"
            keyboardType="numeric"
          />

          <Text style={styles6_mp.etiquetaCampo}>Notas del Servicio (Opcional)</Text>
          <TextInput
            style={[styles6_mp.campo, styles6_mp.campoMultilinea]}
            value={notas}
            onChangeText={setNotas}
            placeholder="Cambio de aceite sintético 10W-40, revisión de pastillas de freno y ajuste de cadena."
            multiline
            numberOfLines={3}
            textAlignVertical="top"
          />

          {error !== null && (
            <View style={styles6_mp.bannerError}>
              <Text style={styles6_mp.bannerErrorTexto}>{error}</Text>
            </View>
          )}

          <Pressable
            style={({ pressed }) => [
              styles6_mp.boton,
              pressed && { opacity: 0.8 },
            ]}
            onPress={onAgregar}
          >
            <Text style={styles6_mp.textoBoton}>Guardar Registro</Text>
          </Pressable>
        </ScrollView>
      </SafeAreaView>
    </KeyboardAvoidingView>
  )
}

const styles6_mp = StyleSheet.create({
  raiz: { flex: 1, backgroundColor: '#f0f4f8' },
  cabecera: {
    backgroundColor: '#1565c0',
    paddingHorizontal: 16,
    paddingVertical: 14,
  },
  cabeceraTitulo: { fontSize: 18, fontWeight: '700', color: '#fff' },
  cabeceraPlataforma: { fontSize: 11, color: '#90caf9', marginTop: 2 },
  cuerpo: { padding: 20, paddingBottom: 40 },
  etiquetaCampo: { fontSize: 13, fontWeight: '600', color: '#444', marginBottom: 4 },
  campo: {
    backgroundColor: '#fff',
    borderWidth: 1,
    borderColor: '#cfd8dc',
    borderRadius: 8,
    paddingHorizontal: 12,
    paddingVertical: 10,
    fontSize: 15,
    color: '#1a1a1a',
    marginBottom: 16,
    ...Platform.select({
      ios: {
        shadowColor: '#000',
        shadowOpacity: 0.06,
        shadowRadius: 3,
        shadowOffset: { width: 0, height: 1 },
      },
      android: { elevation: 1 },
    }),
  },
  campoMultilinea: { height: 80, paddingTop: 10 },
  bannerError: {
    backgroundColor: '#ffebee',
    borderRadius: 8,
    padding: 12,
    marginBottom: 16,
    borderLeftWidth: 3,
    borderLeftColor: '#e53935',
  },
  bannerErrorTexto: { fontSize: 13, color: '#c62828' },
  boton: {
    backgroundColor: '#1565c0',
    borderRadius: 8,
    paddingVertical: 14,
    alignItems: 'center',
  },
  textoBoton: { color: '#fff', fontWeight: '700', fontSize: 16 },
})