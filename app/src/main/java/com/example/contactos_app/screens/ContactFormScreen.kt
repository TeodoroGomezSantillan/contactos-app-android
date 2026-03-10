package com.example.contactos_app.screens

import android.net.Uri
import android.util.Patterns
import android.widget.ImageView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.contactos_app.data.Contact
import com.example.contactos_app.viewmodel.ContactViewModel

@Composable
fun ContactFormScreen(
    viewModel: ContactViewModel,
    contactId: Int? = null,
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    val headerBlue = Color(0xFF6679B7)
    val screenBg = Color(0xFFF4EFF5)
    val white = Color.White
    val textDark = Color(0xFF2F2F2F)
    val labelColor = Color(0xFF8D8D8D)
    val borderColor = Color(0xFFB8B1B9)
    val buttonBlue = Color(0xFF6679B7)
    val errorRed = Color(0xFFD32F2F)
    val placeholderCircle = Color(0xFF8EA3E0)

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var photoUri by remember { mutableStateOf<String?>(null) }

    var nameError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var duplicateError by remember { mutableStateOf(false) }

    val contact = contactId?.let { viewModel.getContactById(it) }
    val context = LocalContext.current
    val isEditing = contactId != null

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        photoUri = uri?.toString()
    }

    LaunchedEffect(contactId) {
        contact?.let {
            name = it.name
            phone = it.phone
            email = it.email
            photoUri = it.photoUri
        }
    }

    fun validateName(value: String): String? {
        if (value.isBlank()) return "El nombre es obligatorio"
        if (value.length < 3) return "Debe tener al menos 3 letras"
        if (value.length > 40) return "Máximo 40 caracteres"
        if (!value.matches(Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$"))) {
            return "Solo letras y espacios"
        }
        return null
    }

    fun validatePhone(value: String): String? {
        if (value.isBlank()) return "El teléfono es obligatorio"
        if (!value.matches(Regex("^[0-9]+$"))) return "Solo números"
        if (value.length != 10) return "Debe tener 10 dígitos"
        return null
    }

    fun validateEmail(value: String): String? {
        if (value.isBlank()) return "El correo es obligatorio"
        if (value.length > 60) return "Máximo 60 caracteres"
        if (!Patterns.EMAIL_ADDRESS.matcher(value).matches()) {
            return "Correo no válido"
        }
        return null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(screenBg)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(285.dp)
                .background(headerBlue)
                .statusBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 4.dp, top = 2.dp, end = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Regresar",
                        tint = white
                    )
                }

                Text(
                    text = if (isEditing) "Editar Contacto" else "Nuevo Contacto",
                    color = white,
                    fontSize = 17.sp
                )
            }

            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(128.dp)
                        .clip(CircleShape)
                        .clickable { imagePickerLauncher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    if (!photoUri.isNullOrEmpty()) {
                        AndroidView(
                            factory = {
                                ImageView(context).apply {
                                    scaleType = ImageView.ScaleType.CENTER_CROP
                                }
                            },
                            update = {
                                it.setImageURI(Uri.parse(photoUri))
                            },
                            modifier = Modifier
                                .size(128.dp)
                                .clip(CircleShape)
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(128.dp)
                                .clip(CircleShape)
                                .background(placeholderCircle),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = name.firstOrNull()?.uppercase() ?: "?",
                                color = white,
                                fontSize = 42.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = if (name.isBlank()) "Nombre del contacto" else name,
                    color = white,
                    fontSize = 17.sp
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 12.dp)
        ) {
            Text(
                text = "Nombre",
                color = labelColor,
                fontSize = 10.sp,
                modifier = Modifier.padding(start = 8.dp, bottom = 2.dp)
            )

            OutlinedTextField(
                value = name,
                onValueChange = {
                    if (it.length <= 40) {
                        name = it.filter { ch ->
                            ch.isLetter() || ch.isWhitespace() ||
                                    ch in listOf('á', 'é', 'í', 'ó', 'ú', 'Á', 'É', 'Í', 'Ó', 'Ú', 'ñ', 'Ñ')
                        }
                        nameError = validateName(name)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                singleLine = true,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Nombre",
                        tint = Color(0xFF4B4B4B)
                    )
                },
                shape = RoundedCornerShape(9.dp),
                isError = nameError != null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = textDark,
                    unfocusedTextColor = textDark,
                    focusedBorderColor = borderColor,
                    unfocusedBorderColor = borderColor,
                    focusedContainerColor = white,
                    unfocusedContainerColor = white,
                    cursorColor = buttonBlue
                )
            )

            if (nameError != null) {
                Text(
                    text = nameError!!,
                    color = errorRed,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Correo",
                color = labelColor,
                fontSize = 10.sp,
                modifier = Modifier.padding(start = 8.dp, bottom = 2.dp)
            )

            OutlinedTextField(
                value = email,
                onValueChange = {
                    if (it.length <= 60) {
                        email = it
                        emailError = validateEmail(email)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                singleLine = true,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "Correo",
                        tint = Color(0xFF4B4B4B)
                    )
                },
                shape = RoundedCornerShape(9.dp),
                isError = emailError != null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = textDark,
                    unfocusedTextColor = textDark,
                    focusedBorderColor = borderColor,
                    unfocusedBorderColor = borderColor,
                    focusedContainerColor = white,
                    unfocusedContainerColor = white,
                    cursorColor = buttonBlue
                )
            )

            if (emailError != null) {
                Text(
                    text = emailError!!,
                    color = errorRed,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Móvil",
                color = labelColor,
                fontSize = 10.sp,
                modifier = Modifier.padding(start = 8.dp, bottom = 2.dp)
            )

            OutlinedTextField(
                value = phone,
                onValueChange = {
                    phone = it.filter { ch -> ch.isDigit() }.take(10)
                    phoneError = validatePhone(phone)
                    duplicateError = false
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                singleLine = true,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = "Teléfono",
                        tint = Color(0xFF4B4B4B)
                    )
                },
                shape = RoundedCornerShape(9.dp),
                isError = phoneError != null || duplicateError,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = textDark,
                    unfocusedTextColor = textDark,
                    focusedBorderColor = borderColor,
                    unfocusedBorderColor = borderColor,
                    focusedContainerColor = white,
                    unfocusedContainerColor = white,
                    cursorColor = buttonBlue
                )
            )

            if (phoneError != null) {
                Text(
                    text = phoneError!!,
                    color = errorRed,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            Button(
                onClick = {
                    nameError = validateName(name)
                    emailError = validateEmail(email)
                    phoneError = validatePhone(phone)
                    duplicateError = false

                    val contactExists = viewModel.contacts.any {
                        it.phone == phone && it.id != contactId
                    }

                    if (contactExists) {
                        duplicateError = true
                        return@Button
                    }

                    if (nameError == null && emailError == null && phoneError == null) {
                        if (contactId == null) {
                            viewModel.addContact(
                                name = name.trim(),
                                phone = phone.trim(),
                                email = email.trim(),
                                photoUri = photoUri
                            )
                        } else {
                            val updatedContact = Contact(
                                id = contactId,
                                name = name.trim(),
                                phone = phone.trim(),
                                email = email.trim(),
                                photoUri = photoUri
                            )
                            viewModel.updateContact(updatedContact)
                        }
                        onSaveSuccess()
                    }
                },
                modifier = Modifier
                    .    fillMaxWidth()
                    .height(46.dp),
                shape = RoundedCornerShape(9.dp),
                colors = ButtonDefaults.buttonColors(containerColor = buttonBlue)
            ) {
                Text(
                    text = if (isEditing) "Actualizar" else "Guardar",
                    color = white,
                    fontSize = 13.sp
                )
            }

            if (duplicateError) {
                Text(
                    text = "Este numero telefonico ya existe",
                    color = errorRed,
                    fontSize = 13.sp,
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}