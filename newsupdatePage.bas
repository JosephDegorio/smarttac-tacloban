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
	Private lblheader1 As Label
	Private pnl1 As Panel
	Private SwiftButton1 As SwiftButton
	Private lblnonewupdate As Label
	Private lblnoupdatesyet As Label
	Private lbliconnonews As Label
	Private B4XSwitch1 As B4XSwitch
	Private lblshowactive As Label
	Private pnllblandswitch As Panel
	Private pnlsercererror As Panel
	Private lblerrorserver As Label
	Private pnlsNoNewsYet As Panel
	
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	'load the layout to Root
	Root.LoadLayout("newsupdatepage")
	
	AS_TabMenuAdvanced1.AddTab("Home",xui.LoadBitmap(File.DirAssets,"homeena.png"),xui.LoadBitmap(File.DirAssets,"homedis.png"))
	AS_TabMenuAdvanced1.AddTab("News",xui.LoadBitmap(File.DirAssets,"newsena.png"),xui.LoadBitmap(File.DirAssets,"newsdis.png"))
	AS_TabMenuAdvanced1.AddTab("Email",xui.LoadBitmap(File.DirAssets,"emailena.png"),xui.LoadBitmap(File.DirAssets,"emaildis.png"))
	AS_TabMenuAdvanced1.AddTab("History",xui.LoadBitmap(File.DirAssets,"hist2.png"),xui.LoadBitmap(File.DirAssets,"hist2.png"))
	AS_TabMenuAdvanced1.AddTab("Account",xui.LoadBitmap(File.DirAssets,"user2.png"),xui.LoadBitmap(File.DirAssets,"user2.png"))
	
End Sub



Private Sub B4XPage_Appear	
	B4XSwitch1.Value = True
	'-- dirty white color for the navigation bar
	AS_TabMenuAdvanced1.Index = 1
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