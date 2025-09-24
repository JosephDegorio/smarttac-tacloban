B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=9.85
@EndOfDesignText@
#Region Shared Files
#CustomBuildAction: folders ready, %WINDIR%\System32\Robocopy.exe,"..\..\Shared Files" "..\Files"
'Ctrl + click to sync files: ide://run?file=%WINDIR%\System32\Robocopy.exe&args=..\..\Shared+Files&args=..\Files&FilesSync=True
#End Region

Sub Class_Globals
	Private Root As B4XView
	Private xui As XUI
	Private txtEmail As EditText
	Private txtPassword As EditText
	Private btnSignIn As Button
	Private lblCreateAccount As Label
	Private imgPasswordToggle As ImageView
	Private lblTitle As Label
	Private lblSubtitle As Label
	Private lblCopyright1 As Label
	Private lblCopyright2 As Label
	Private imgLogo As ImageView
	Private isPasswordVisible As Boolean = False
End Sub

Public Sub Initialize
	'Initialize the login page
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	Root.LoadLayout("loginpage")
	
	'Set up password toggle functionality
	imgPasswordToggle.Tag = txtPassword
	
	'Set up click events
	btnSignIn.Tag = Me
	lblCreateAccount.Tag = Me
	
	'Set up the UI elements
	SetupUI
End Sub

Private Sub SetupUI
	'Set the background color to match the design
	Root.Color = xui.Color_Blue
	
	'Configure the password toggle
	imgPasswordToggle.Tag = txtPassword
	
	'Set up text colors and styles
	lblTitle.TextColor = xui.Color_White
	lblSubtitle.TextColor = xui.Color_White
	lblCopyright1.TextColor = xui.Color_White
	lblCopyright2.TextColor = xui.Color_White
	
	'Set up input field colors
	txtEmail.TextColor = xui.Color_Black
	txtPassword.TextColor = xui.Color_Black
	
	'Set up button styling
	btnSignIn.TextColor = xui.Color_Blue
End Sub

Sub btnSignIn_Click
	'Handle sign in button click
	Dim email As String = txtEmail.Text.Trim
	Dim password As String = txtPassword.Text.Trim
	
	If email.Length = 0 Then
		ToastMessageShow("Please enter your email", False)
		Return
	End If
	
	If password.Length = 0 Then
		ToastMessageShow("Please enter your password", False)
		Return
	End If
	
	'Show loading
	ProgressDialogShow("Signing in...")
	
	'Simulate login process (replace with actual login logic)
	Sleep(1000)
	ProgressDialogHide
	
	'For now, just show success and navigate to main page
	ToastMessageShow("Login successful!", False)
	
	'Navigate to main page
	B4XPages.ShowPage("MainPage")
End Sub

Sub lblCreateAccount_Click
	'Handle create account link click
	ToastMessageShow("Create account functionality will be implemented", False)
End Sub

Private Sub imgPasswordToggle_Click
	'Toggle password visibility
	Dim et As EditText = imgPasswordToggle.Tag
	
	If isPasswordVisible Then
		et.InputType = 0x00000091 'TYPE_TEXT_VARIATION_PASSWORD
		isPasswordVisible = False
	Else
		et.InputType = 0x00000001 'TYPE_TEXT
		isPasswordVisible = True
	End If
End Sub

'Return true if the back key should be handled by the OS
Private Sub B4XPage_CloseRequest As ResumableSub
	'Show exit confirmation
	Dim pm0 As String
	DateTime.DateFormat = "yyyy"
	pm0 = DateTime.Date(DateTime.Now)
	Msgbox2Async("Exit application?", "Smart Tacloban " & pm0, "Yes", "Cancel", "Main page", LoadBitmap(File.DirAssets, "icon.png"), False)
	Wait For Msgbox_Result (Result As Int)
	If Result = DialogResponse.POSITIVE Then
		ExitApplication
	End If
	Return False
End Sub