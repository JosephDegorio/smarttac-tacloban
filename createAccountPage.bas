B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=12.8
@EndOfDesignText@
Sub Class_Globals
	Dim gd As GradientMaker
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	Private clv1 As CustomListView
	Private lbl As Label
	Private pnl11 As Panel
	Dim UserInfo(10) As String
	Private txtField As AS_TextFieldAdvanced
	
	' Global Spinners for dropdown fields
	Private spnGender As Spinner
	Private spnCivilStatus As Spinner
	Private spnNationality As Spinner
	
	' Global text fields for each input
	Private txtFirstName As AS_TextFieldAdvanced
	Private txtLastName As AS_TextFieldAdvanced
	Private txtBirthday As AS_TextFieldAdvanced
	Private txtContact As AS_TextFieldAdvanced
	Private txtEmail As AS_TextFieldAdvanced
	
	' Password field
	Private txtPassword As EditText
	Private imgPasswordToggle As ImageView
	Private isPasswordVisible As Boolean = False
	
	' Map to store field references
	Private fieldMap As Map
	Private capsIt As CapitalLetter
	Private lblheader1 As Label
	
	Private IME As IME
	
End Sub

Public Sub Initialize As Object
	Return Me
End Sub

Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	Root.LoadLayout("CreateAccount")
	B4XPages.SetTitle(Me, "Create account")
	gd.Initialize
	gd.SetGradient(pnl11, "TOP_BOTTOM", Array(0xFF003BA5, 0xFF37517E))
    
	' Initialize UserInfo array with field names
	UserInfo = Array As String("First Name", "Last Name", "Birthday", "Gender", "Civil Status", "Nationality", "Contact No.", "Email", "Password","label","button")
	
	' Initialize field map
	fieldMap.Initialize
	capsIt.Initialize
	
	' Initialize IME for keyboard handling
	' Initialize IME for keyboard handling - CORRECTED
	
	IME.Initialize("")
	
	'--------------------------------------------------
	
End Sub

Private Sub B4XPage_Appear
	Log("Create account form!")
	clv1.Clear ' Clear existing items
	For i = 0 To UserInfo.Length - 1
		clv1.Add(CreateListItem(UserInfo(i), i), UserInfo(i))
	Next
	Dim jo As JavaObject
	jo.InitializeContext
	jo.RunMethodJO("getWindow", Null).RunMethod("setNavigationBarColor", Array(Colors.RGB(55,81,126)))
	
	' Add one extra blank item for keyboard space
	Dim extraPanel As B4XView = xui.CreatePanel("")
	extraPanel.SetLayoutAnimated(0, 0, 0, clv1.AsView.Width, 250dip)
	extraPanel.Color = Colors.Transparent
	clv1.Add(extraPanel, "keyboard_space")
End Sub

' Add padding to scroll view


Private Sub CreateListItem(Text As String, Index As Int) As B4XView
	Dim p As B4XView = xui.CreatePanel("")
	p.SetLayoutAnimated(0, 0, 0, clv1.AsView.Width, 70dip)
	If Index < 9 Then
		p.LoadLayout("FieldItem") ' Load layout containing AS_TextFieldAdvanced named txtfield
		' Use the txtfield from the layout (already added by LoadLayout)
		' Ensure txtfield is named "txtfield" in the FieldItem.bal layout
		txtField.Title.Text = Text ' Set the title to the field name (e.g., "First Name")
		txtField.TextField.Text = "" ' Initialize with empty text
		txtField.Tag = Text ' Set tag for data retrieval
		'txtField.TextField.EditTextHint = "Enter " & Text & " (Required)"
		
		' Set all fields as required
		txtField.setRequiredField(True)
		
		' Store field reference in map
		fieldMap.Put(Text, txtField)
	End If
	
	
	' Set up Spinners for specific fields
	If Text = "Gender" Then
		' Hide the AS_TextFieldAdvanced and create Spinner for Gender
		txtField.TextField.Visible = False
		spnGender.Initialize("spnGender_ItemClick")
		spnGender.TextColor = Colors.Black
		spnGender.Tag = Text ' Set tag for data retrieval
		spnGender.Add("Male")
		spnGender.Add("Female")
		spnGender.SelectedIndex = 0
		p.AddView(spnGender, 5%x, 30dip, p.Width - 10%x, 40dip)
		Log("Gender Spinner created")
	Else If Text = "Civil Status" Then
		' Hide the AS_TextFieldAdvanced and create Spinner for Civil Status
		txtField.TextField.Visible = False
		spnCivilStatus.Initialize("spnCivilStatus_ItemClick")
		spnCivilStatus.TextColor = Colors.Black
		spnCivilStatus.Tag = Text ' Set tag for data retrieval
		spnCivilStatus.Add("Single")
		spnCivilStatus.Add("Married")
		spnCivilStatus.Add("Divorced")
		spnCivilStatus.Add("Widowed")
		spnCivilStatus.SelectedIndex = 0
		p.AddView(spnCivilStatus, 5%x, 30dip, p.Width - 10%x, 40dip)
		Log("Civil Status Spinner created")
	Else If Text = "Nationality" Then
		' Hide the AS_TextFieldAdvanced and create Spinner for Nationality
		txtField.TextField.Visible = False
		spnNationality.Initialize("spnNationality_ItemClick")
		spnNationality.TextColor = Colors.Black
		spnNationality.Tag = Text ' Set tag for data retrieval
		spnNationality.Add("Filipino")
		spnNationality.Add("Foreign")
		spnNationality.SelectedIndex = 0
		p.AddView(spnNationality, 5%x, 30dip, p.Width - 10%x, 40dip)
		Log("Nationality Spinner created")
	Else If Text = "Password" Then 
		' Hide the AS_TextFieldAdvanced and create custom password field
		txtField.TextField.Visible = False
		
		' Create title label (like AS_TextFieldAdvanced title)
		'lblPasswordTitle.Initialize("")
		'lblPasswordTitle.Text = Text
		'lblPasswordTitle.TextColor = Colors.White
		'lblPasswordTitle.TextSize = 14
		'p.AddView(lblPasswordTitle, 5%x, 0, p.Width, 30dip)
		
				' Create password EditText with same styling as AS_TextFieldAdvanced
				txtPassword.Initialize("txtPassword")
				txtPassword.InputType = 0x00000091 'TYPE_TEXT_VARIATION_PASSWORD (hidden by default)
				txtPassword.TextColor = Colors.Black
				txtPassword.Tag = Text ' Set tag for data retrieval
				'txtPassword.Hint = "Enter " & Text & " (Required)"
				txtPassword.Color = Colors.White
				txtPassword.PasswordMode = True
				p.AddView(txtPassword, 5%x, 30dip, p.Width - 40dip, 38dip)
				
				' Add TextChanged event to clear highlights when user types
				
		
		' Create password toggle button (eye icon)
		imgPasswordToggle.Initialize("imgPasswordToggle")
		imgPasswordToggle.Tag = txtPassword
		imgPasswordToggle.SetBackgroundImage(LoadBitmap(File.DirAssets, "visible.png"))
		p.AddView(imgPasswordToggle, p.Width - 45dip, 35dip, 33dip, 33dip)
		
		' Add label after password field
		Log("Custom password field created with same design")
	Else If Text = "label" Then
		' Create terms and conditions label
		
		Dim lblTerms As Label
		lblTerms.Initialize("")
		lblTerms.Text = "By creating an account, you agree to the "
		lblTerms.TextSize = 12
		lblTerms.TextColor = Colors.White
		lblTerms.Gravity = Gravity.CENTER
		p.AddView(lblTerms, 5%x, -5dip, p.Width - 10%x, 50dip)
		Dim lblTerms2 As Label
		lblTerms2.Initialize("")
		lblTerms2.Text = "Terms & Conditions And Private Policy"
		lblTerms2.TextSize = 14
		lblTerms2.TextColor = Colors.White
		lblTerms2.Gravity = Gravity.CENTER
		p.AddView(lblTerms2, 5%x, 9dip, p.Width - 10%x, 50dip)
		Log("Terms and conditions label created")
	Else If Text = "button" Then
		' Create Create Account button with gradient and border
		Dim btnCreateAccount As Button
		btnCreateAccount.Initialize("btnCreateAccount")
		btnCreateAccount.Text = "Create Account"
		btnCreateAccount.TextSize = 16
		btnCreateAccount.TextColor = Colors.RGB(55,81,126)
		
		' Apply ColorDrawable background
		Private cdw As ColorDrawable
		cdw.Initialize(Colors.RGB(244,244,244), 10dip)
		btnCreateAccount.Background = cdw
		
		p.AddView(btnCreateAccount, 5%x, 5dip, p.Width - 10%x, 45dip)
		Log("Create Account button with gradient and border created")
	
	End If
	
	If Index < 9 Then
		txtField.Refresh
	End If
    
	Log("Added item: " & Text & " at index: " & Index)
	Return p ' Return the panel
End Sub

Sub spnGender_ItemClick (Index As Int, Value As Object)
	Log("*** GENDER SPINNER EVENT TRIGGERED ***")
	Log("Gender Spinner - Selected index: " & Index & ", Value: " & Value)
End Sub

Sub spnCivilStatus_ItemClick (Index As Int, Value As Object)
	Log("*** CIVIL STATUS SPINNER EVENT TRIGGERED ***")
	Log("Civil Status Spinner - Selected index: " & Index & ", Value: " & Value)
End Sub

Sub spnNationality_ItemClick (Index As Int, Value As Object)
	Log("*** NATIONALITY SPINNER EVENT TRIGGERED ***")
	Log("Nationality Spinner - Selected index: " & Index & ", Value: " & Value)
End Sub

Private Sub imgPasswordToggle_Click
	'Toggle password visibility
	Dim textLength As Int = txtPassword.Text.Length
	Log(textLength)
	If isPasswordVisible Then
		'Hide password - show dots
		txtPassword.InputType = 0x00000091 'TYPE_TEXT_VARIATION_PASSWORD
		isPasswordVisible = False
		txtPassword.PasswordMode = True
		Log("Password hidden")
		
		' Position cursor at the end when hiding password
		txtPassword.SelectionStart = textLength
	Else
		'Show password - show text
		txtPassword.InputType = 0x00000001 'TYPE_TEXT
		isPasswordVisible = True
		txtPassword.PasswordMode = False
		Log("Password shown")
		txtPassword.SelectionStart = textLength
	End If
	
	' Request focus to keep the field active
	txtPassword.RequestFocus
End Sub

' Password field text changed event - clear highlights when user types
Private Sub txtPassword_TextChanged (Old As String, New As String)
	Log("Password characters: " & New.Length & " - Text: '" & New & "'")
	
	' Clear highlight when user starts typing
	If New.Trim <> "" Then
		txtPassword.Color = Colors.White
	End If
End Sub

Private Sub btnCreateAccount_Click
	Log("Create Account button clicked!")
	
	' Collect all form data first
	Dim formData As Map
	formData.Initialize
	Dim emptyFields As List
	emptyFields.Initialize
	
	' Collect data from all fields
	For i = 0 To clv1.Size - 1
		Dim fieldName As String = capsIt.NameToProperCase(clv1.GetValue(i))
		
		If fieldName = "Gender" Then
			formData.Put(fieldName, spnGender.SelectedItem)
			Log(fieldName & ": " & spnGender.SelectedItem)
		Else If fieldName = "Civil Status" Then
			formData.Put(fieldName, spnCivilStatus.SelectedItem)
			Log(fieldName & ": " & spnCivilStatus.SelectedItem)
		Else If fieldName = "Nationality" Then
			formData.Put(fieldName, spnNationality.SelectedItem)
			Log(fieldName & ": " & spnNationality.SelectedItem)
		Else If fieldName = "Password" Then
			formData.Put(fieldName, txtPassword.Text)
			Log(fieldName & ": " & txtPassword.Text)
		Else If fieldName <> "label" And fieldName <> "button" Then
			' Get text field value from the fieldMap
			Dim txtFieldRef As AS_TextFieldAdvanced = fieldMap.Get(fieldName)
			formData.Put(fieldName, txtFieldRef.Text)
			Log(fieldName & ": " & txtFieldRef.Text)
		End If
	Next
	
	' Validate all fields are filled
	For Each key As String In formData.Keys
		Dim value As String = formData.Get(key)
		If value.Trim = "" Then
			emptyFields.Add(key)
		End If
	Next
	
	' Check if any fields are empty
	If emptyFields.Size > 0 Then
		Log("❌ VALIDATION FAILED - Please fill all required fields:")
		For i = 0 To emptyFields.Size - 1
			Log("   • " & emptyFields.Get(i) & " is required")
		Next
		Log("Please complete all fields before creating account.")
		
		' Highlight empty fields with red border
		HighlightEmptyFields(emptyFields)
		Return ' Exit without showing summary
	End If
	
	' All fields are filled - show success message and summary
	Log("✅ VALIDATION PASSED - All fields completed!")
	
	' Clear any previous highlights
	ClearFieldHighlights
	
	Log("Form data collected: " & formData.Size & " fields")
	
	' Display captured data in a user-friendly format
	Log("=== CAPTURED FORM DATA ===")
	For Each key As String In formData.Keys
		Log(key & ": " & formData.Get(key))
	Next
	Log("=== END FORM DATA ===")
	
	' Show a summary
	Log("Summary:")
	Log("- Text Fields: " & (formData.Size - 3) & " completed")
	Log("- Dropdown Fields: 3 completed (Gender, Civil Status, Nationality)")
	Log("- Password Field: 1 completed")
	Log("🎉 Account creation data is ready!")
End Sub

' Function to highlight empty fields with red border
Private Sub HighlightEmptyFields(emptyFields As List)
	For i = 0 To emptyFields.Size - 1
		Dim fieldName As String = emptyFields.Get(i)
		
		If fieldName = "Password" Then
			' Highlight password field
			txtPassword.Color = Colors.RGB(255, 200, 200) ' Light red background
		Else If fieldName = "Gender" Or fieldName = "Civil Status" Or fieldName = "Nationality" Then
			' Highlight spinner fields - we can't easily change spinner color, so we'll log it
			Log("⚠️ " & fieldName & " field needs to be selected")
		Else
			' Highlight text fields
			Dim txtFieldRef As AS_TextFieldAdvanced = fieldMap.Get(fieldName)
			txtFieldRef.setBackgroundColor(Colors.RGB(255, 200, 200)) ' Light red background
		End If
	Next
End Sub

' Function to clear all field highlights
Private Sub ClearFieldHighlights
	' Reset password field color
	txtPassword.Color = Colors.White
	
	' Reset all text field colors
	For Each key As String In fieldMap.Keys
		Dim txtFieldRef As AS_TextFieldAdvanced = fieldMap.Get(key)
		txtFieldRef.setBackgroundColor(Colors.White)
	Next
End Sub

' Add this event handler
Private Sub IME_HeightChanged(NewHeight As Int, OldHeight As Int)
	Log("Keyboard height changed: " & NewHeight & " (was: " & OldHeight & ")")
	
	' Adjust CustomListView height when keyboard appears/disappears
	If NewHeight > 0 Then
		' Keyboard is visible - reduce CustomListView height
		Dim availableHeight As Int = Root.Height - NewHeight
		clv1.AsView.Height = availableHeight - 50dip ' Leave some margin
		Log("Keyboard visible - CustomListView height: " & clv1.AsView.Height)
	Else
		' Keyboard is hidden - restore full height
		clv1.AsView.Height = Root.Height - 100dip ' Adjust as needed
		Log("Keyboard hidden - CustomListView height: " & clv1.AsView.Height)
	End If
	
	' Refresh the layout
	'clv1.AsView.i
End Sub