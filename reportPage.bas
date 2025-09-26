B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=12.8
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	Private AS_TabMenuAdvanced1 As AS_TabMenuAdvanced
	Private pnl1 As Panel
	Private lblheader1 As Label
	Private lblicon As Label
	Private lblsubmitInq As Label
	
	Private btnemailsend As Button
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'load the layout to Root
	Root.LoadLayout("sendreports")
	
	AS_TabMenuAdvanced1.AddTab("Home",xui.LoadBitmap(File.DirAssets,"homeena.png"),xui.LoadBitmap(File.DirAssets,"homedis.png"))
	AS_TabMenuAdvanced1.AddTab("News",xui.LoadBitmap(File.DirAssets,"newsena.png"),xui.LoadBitmap(File.DirAssets,"newsdis.png"))
	AS_TabMenuAdvanced1.AddTab("Email",xui.LoadBitmap(File.DirAssets,"emailena.png"),xui.LoadBitmap(File.DirAssets,"emaildis.png"))
	AS_TabMenuAdvanced1.AddTab("History",xui.LoadBitmap(File.DirAssets,"hist2.png"),xui.LoadBitmap(File.DirAssets,"hist2.png"))
	AS_TabMenuAdvanced1.AddTab("Account",xui.LoadBitmap(File.DirAssets,"user2.png"),xui.LoadBitmap(File.DirAssets,"user2.png"))
	
	
	Private cs As CSBuilder
	
	cs.Initialize.Size(15).Typeface(Typeface.DEFAULT).Color(0xFF000000).Bold.Append("Submit Inquiry").pop.Size(14).Color(0xFFD3D3D3).Append( CRLF & CRLF & "Send us an email if you encounter any problems or" & CRLF & "you have some inquiries about the app.").PopAll
	lblsubmitInq.Text = cs
	
End Sub



Private Sub B4XPage_Appear
	'-- dirty white color for the navigation bar
	AS_TabMenuAdvanced1.Index = 2
	AS_TabMenuAdvanced1.Refresh
	Dim jo As JavaObject
	jo.InitializeContext
	jo.RunMethodJO("getWindow", Null).RunMethod("setNavigationBarColor", Array(Colors.RGB(229,227,227)))
End Sub


Private Sub AS_TabMenuAdvanced1_TabClick (Index As Int)
	Log("TabClick: " & Index)
	If Index = 0 Then ' home
		B4XPages.ShowPage("MainPageeboss")
	Else If Index = 1 Then ' news
		B4XPages.ShowPage("NewsUpdatePage")
	Else If Index = 2 Then ' email
		B4XPages.ShowPage("ReportPage")
	Else iF Index = 3 Then ' history
		B4XPages.ShowPage("TheHistoryPage")
	Else iF Index = 4 Then ' account
		B4XPages.ShowPage("AccountPage")
	End If
	
End Sub