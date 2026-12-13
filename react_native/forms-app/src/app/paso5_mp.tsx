import { useState } from 'react'
import { Alert, Pressable, SafeAreaView, ScrollView, TextInput, StyleSheet, Text, View } from 'react-native'

// Regex simple para placa ecuatoriana (ej. UIO-0909)
const REGEX_PLACA = /^[A-Z]{3}-\d{3,4}$/

type CamposFormulario = {
  modelo: string
  placa: string
  cilindraje: string
}

type ErroresFormulario = {
  modelo: string | null
  placa: string | null
  cilindraje: string | null
}

function validar(campos: CamposFormulario): ErroresFormulario {
  const errores: ErroresFormulario = { modelo: null, placa: null, cilindraje: null }

  // Modelo: obligatorio, al menos 3 caracteres
  if (campos.modelo.trim().length === 0) {
    errores.modelo = 'El modelo es obligatorio'
  } else if (campos.modelo.trim().length < 3) {
    errores.modelo = 'El modelo debe tener al menos 3 caracteres'
  }

  // Placa: formato XXX-000 o XXX-0000
  if (campos.placa.trim().length === 0) {
    errores.placa = 'La placa es obligatoria'
  } else if (!REGEX_PLACA.test(campos.placa.trim().toUpperCase())) {
    errores.placa = 'Formato inválido (ej. UIO-0909)'
  }

  // Cilindraje: número entre 50 y 2500
  const numeroCilindraje = Number(campos.cilindraje)
  if (campos.cilindraje.trim().length === 0) {
    errores.cilindraje = 'El cilindraje es obligatorio'
  } else if (!Number.isInteger(numeroCilindraje) || numeroCilindraje < 50 || numeroCilindraje > 2500) {
    errores.cilindraje = 'Cilindraje inválido (50 – 2500 cc)'
  }

  return errores
}

function hayErrores(errores: ErroresFormulario): boolean {
  return Object.values(errores).some((e) => e !== null)
}

function CampoConError({
  etiqueta,
  children,
  error,
}: {
  etiqueta: string
  children: React.ReactNode
  error: string | null
}) {
  return (
    <View style={styles5_mp.campoWrapper}>
      <Text style={styles5_mp.etiqueta}>{etiqueta}</Text>
      {children}
      {error !== null && <Text style={styles5_mp.textoError}>{error}</Text>}
    </View>
  )
}

export function Paso5Mp() {
  const [campos, setCampos] = useState<CamposFormulario>({
    modelo: '',
    placa: '',
    cilindraje: '',
  })
  const [errores, setErrores] = useState<ErroresFormulario>({
    modelo: null,
    placa: null,
    cilindraje: null,
  })
  const [enviado, setEnviado] = useState(false)

  function actualizarCampo(campo: keyof CamposFormulario, valor: string) {
    setCampos((prev) => ({ ...prev, [campo]: valor }))
    if (errores[campo] !== null) {
      setErrores((prev) => ({ ...prev, [campo]: null }))
    }
  }

  function onSubmit() {
    const nuevosErrores = validar(campos)
    setErrores(nuevosErrores)
    if (hayErrores(nuevosErrores)) return

    setEnviado(true)
    Alert.alert(
      'Motocicleta agregada',
      `${campos.modelo} · Placa: ${campos.placa.toUpperCase()} · ${campos.cilindraje}cc`,
      [
        {
          text: 'Agregar otra',
          onPress: () => {
            setCampos({ modelo: '', placa: '', cilindraje: '' })
            setErrores({ modelo: null, placa: null, cilindraje: null })
            setEnviado(false)
          },
        },
      ]
    )
  }

  return (
    <SafeAreaView style={styles5_mp.contenedor}>
      <ScrollView
        contentContainerStyle={styles5_mp.scroll}
        keyboardShouldPersistTaps="handled"
      >
        <Text style={styles5_mp.titulo}>Agregar Motocicleta</Text>
        <Text style={styles5_mp.subtitulo}>
          Los campos marcados con * son obligatorios
        </Text>

        <CampoConError etiqueta="Modelo de la motocicleta *" error={errores.modelo}>
          <TextInput
            style={[
              styles5_mp.campo,
              errores.modelo !== null && styles5_mp.campoError,
            ]}
            value={campos.modelo}
            onChangeText={(v) => actualizarCampo('modelo', v)}
            placeholder="ej. Yamaha MT-09"
            autoCapitalize="words"
            autoCorrect={false}
            returnKeyType="next"
          />
        </CampoConError>

        <CampoConError etiqueta="Placa *" error={errores.placa}>
          <TextInput
            style={[
              styles5_mp.campo,
              errores.placa !== null && styles5_mp.campoError,
            ]}
            value={campos.placa}
            onChangeText={(v) => actualizarCampo('placa', v)}
            placeholder="UIO-0909"
            autoCapitalize="characters"
            returnKeyType="next"
          />
        </CampoConError>

        <CampoConError etiqueta="Cilindraje (cc) *" error={errores.cilindraje}>
          <TextInput
            style={[
              styles5_mp.campo,
              errores.cilindraje !== null && styles5_mp.campoError,
            ]}
            value={campos.cilindraje}
            onChangeText={(v) => actualizarCampo('cilindraje', v)}
            placeholder="890"
            keyboardType="number-pad"
            returnKeyType="done"
            onSubmitEditing={onSubmit}
          />
        </CampoConError>

        <Pressable
          style={({ pressed }) => [
            styles5_mp.botonEnviar,
            pressed && styles5_mp.botonEnviarPresionado,
            enviado && styles5_mp.botonEnviarExito,
          ]}
          onPress={onSubmit}
        >
          <Text style={styles5_mp.textoBoton}>
            {enviado ? '✓ Registrada' : 'Agregar Motocicleta'}
          </Text>
        </Pressable>
      </ScrollView>
    </SafeAreaView>
  )
}

const styles5_mp = StyleSheet.create({
  contenedor: { flex: 1, backgroundColor: '#f0f4f8' },
  scroll: { padding: 20, paddingBottom: 40 },
  titulo: { fontSize: 20, fontWeight: '700', color: '#1565c0', marginBottom: 4 },
  subtitulo: { fontSize: 12, color: '#888', marginBottom: 20 },
  campoWrapper: { marginBottom: 16 },
  etiqueta: { fontSize: 13, fontWeight: '600', color: '#444', marginBottom: 4 },
  campo: {
    backgroundColor: '#fff',
    borderWidth: 1,
    borderColor: '#cfd8dc',
    borderRadius: 8,
    paddingHorizontal: 12,
    paddingVertical: 10,
    fontSize: 15,
    color: '#1a1a1a',
  },
  campoError: {
    borderColor: '#e53935',
    backgroundColor: '#fff8f8',
  },
  textoError: {
    fontSize: 12,
    color: '#e53935',
    marginTop: 4,
  },
  botonEnviar: {
    backgroundColor: '#1565c0',
    borderRadius: 8,
    paddingVertical: 14,
    alignItems: 'center',
    marginTop: 8,
  },
  botonEnviarPresionado: { backgroundColor: '#0d47a1' },
  botonEnviarExito: { backgroundColor: '#2e7d32' },
  textoBoton: { color: '#fff', fontWeight: '700', fontSize: 16 },
})