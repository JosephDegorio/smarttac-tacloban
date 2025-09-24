B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=12.8
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	Private MapFragment1 As MapFragment
	Private btnback As Button
	Private rp As RuntimePermissions
	Public gmap As GoogleMap
	Private coordLatList,coordLonList As List
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	coordLatList.Initialize
	coordLonList.Initialize
	Root = Root1
	Root.LoadLayout("map_Layout")
	Wait For MapFragment1_Ready
	gmap = MapFragment1.GetMap
	loadCoordinates
	If gmap.IsInitialized Then
		
		'gmap.AddMarker(11.241281, 125.0065651, "Testing 1, 2, 3")
		rp.CheckAndRequest(rp.PERMISSION_ACCESS_FINE_LOCATION)
		Wait For B4XPage_PermissionResult (Permission As String, Result As Boolean)
		If Result Then
	    
			Dim latlon As LatLng
			latlon.Initialize(11.241281,125.0065651)
			Log("GMAP initailized")
			Dim cp As CameraPosition
			cp.Initialize(11.241281,125.0065651, 14)
			gmap.AnimateCamera(cp)
			Sleep(500)
			
			showAll_ECenter
		Else
			Log("No permission!")
		End If
	End If
 
	
	
End Sub


Private Sub btnback_Click
	B4XPages.ShowPage("MainPage")
End Sub

Sub loadCoordinates
	coordLatList.Add(11.25074100782941)
	coordLatList.Add(11.24173100782941)
	coordLatList.Add(11.24623600782941)
	coordLatList.Add(11.24623600782941)
	'----------------------------------
	coordLonList.Add(125.0047931047774)
	coordLonList.Add(125.0047931047774)
	coordLonList.Add(125.0099161047774)
	coordLonList.Add(124.9996701047774)
End Sub


'
Private Sub B4XPage_CloseRequest As ResumableSub
	Dim pm0 As String
	DateTime.DateFormat = "yyyy"
	pm0 = DateTime.Date(DateTime.Now)
	Msgbox2Async("Exit application?", "Smart Tacloban " & pm0, "Yes", "Cancel", "Main page",LoadBitmap(File.DirAssets,"icon.png"), False)
	Wait For Msgbox_Result (Result As Int)
	If Result = DialogResponse.POSITIVE Then
		ExitApplication
	Else If Result = DialogResponse.NEGATIVE Then
		'B4XPages.MainPage.backToMainPage
'		B4XPages.MainPage.cvFloatingBtn1.Top = 90%y
'		B4XPages.MainPage.cvFloatingBtn1.Left = 3%x
		B4XPages.ShowPage("MainPage")
	End If
	Return False
End Sub

Private Sub showAll_ECenter
	For i = 0 To coordLatList.Size-1
		Log(coordLatList.Get(i) &"," & coordLonList.Get(i))
		'gmap.AddMarker(coordLatList.Get(i), coordLonList.Get(i), "Testing " & i) 
		gmap.AddMarker3(coordLatList.Get(i), coordLonList.Get(i),"Center " & i, SetBitmapDensity(LoadBitmap(File.DirAssets, "mpin.png")))
		Sleep(10)
	Next
				
End Sub


Sub SetBitmapDensity(b As Bitmap) As Bitmap
	Dim jo As JavaObject = b
	Dim den As Int = Density * 50
	jo.RunMethod("setDensity", Array(den))
	Return b
End Sub




