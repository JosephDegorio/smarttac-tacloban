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
	
	' Password field
	Private txtPassword As EditText
	Private imgPasswordToggle As ImageView
	Private isPasswordVisible As Boolean = False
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
End Sub

Private Sub B4XPage_Appear
	Log("Create account form!")
	clv1.Clear ' Clear existing items
	For i = 0 To UserInfo.Length - 1
		clv1.Add(CreateListItem(UserInfo(i), i), UserInfo(i))
	Next
End Sub

Private Sub CreateListItem(Text As String, Index As Int) As B4XView
	Dim p As B4XView = xui.CreatePanel("")
	p.SetLayoutAnimated(0, 0, 0, clv1.AsView.Width, 70dip)
	If Index < 9 Then
		p.LoadLayout("FieldItem") ' Load layout containing AS_TextFieldAdvanced named txtfield
		' Use the txtfield from the layout (already added by LoadLayout)
		' Ensure txtfield is named "txtfield" in the FieldItem.bal layout
		txtField.Title.Text = Text ' Set the title to the field name (e.g., "First Name")
		txtField.TextField.Text = "" ' Initialize with empty text
	End If
	
	
	' Set up Spinners for specific fields
	If Text = "Gender" Then
		' Hide the AS_TextFieldAdvanced and create Spinner for Gender
		txtField.TextField.Visible = False
		spnGender.Initialize("spnGender_ItemClick")
		spnGender.TextColor = Colors.Black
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
		txtPassword.Hint = "Enter " & Text
		txtPassword.Color = Colors.White
		txtPassword.PasswordMode = True
		p.AddView(txtPassword, 5%x, 30dip, p.Width - 50dip, 38dip)
		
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

Private Sub btnCreateAccount_Click
	Log("Create Account button clicked!")
	' Add your create account logic here
End Sub
