B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=12.8
@EndOfDesignText@
Sub Class_Globals
	Private Root As B4XView 'ignore
	Private xui As XUI 'ignore
	Private mpnl1 As Panel
	Private lblheader1 As Label
	Private imgLogo As ImageView
	Private lblheader2 As Label
	Private mpnl2 As Panel
	Private lblprofile As Label
	Private lbl12 As Label
	Private lbl13 As Label
	Private lblnotify As Label
	Private mpnl3 As Panel
	Private pnlc1 As Panel
	Private Label1lblbp As Label
	Private lblbp As Label
	Private lblbp1 As Label
	Private pnlc2 As Panel
	Private lblsp1 As Label
	Private pnlc3 As Panel
	Private lblrpt As Label
	Private lblrpt1 As Label
	Private pnlc4 As Panel
	Private lblhc As Label
	Private lblhc1 As Label
	Private imgleaders As ImageView
	Private lblmessageto As Label
	Private btnreadmessage As Button
	Private lblfastertacloban As Label
	Private AS_TabMenuAdvanced1 As AS_TabMenuAdvanced
	Private mpnl5 As Panel
	Private AS_CardSlider1 As AS_CardSlider
	Private pnlcard1 As Panel
	Private lbllinks As Label
	
	Dim lblAicons(5) As Char
	Dim lblAheader1(5) As String
	Dim lblAheader2(5) As String
	
	Private lblcard1 As Label
	Private btncard1 As Button
	Private lbl1card As Label
	Private lbl2card As Label
End Sub

'You can add more parameters here.
Public Sub Initialize As Object
	Return Me
End Sub

'This event will be called once, before the page becomes visible.
Private Sub B4XPage_Created (Root1 As B4XView)
	Root = Root1
	Root.LoadLayout("mainPageeBoss")
'	Dim cs As CSBuilder
'	lblheader1.Text = cs.Initialize.Color(Colors.white).Append("eBOSS Tacloban").PopAll
'	
'	
	AS_TabMenuAdvanced1.AddTab("Home",xui.LoadBitmap(File.DirAssets,"homeena.png"),xui.LoadBitmap(File.DirAssets,"homedis.png"))
	AS_TabMenuAdvanced1.AddTab("News",xui.LoadBitmap(File.DirAssets,"newsena.png"),xui.LoadBitmap(File.DirAssets,"newsdis.png"))
	AS_TabMenuAdvanced1.AddTab("Email",xui.LoadBitmap(File.DirAssets,"emailena.png"),xui.LoadBitmap(File.DirAssets,"emaildis.png"))
	AS_TabMenuAdvanced1.AddTab("History",xui.LoadBitmap(File.DirAssets,"hist2.png"),xui.LoadBitmap(File.DirAssets,"hist2.png"))
	AS_TabMenuAdvanced1.AddTab("Account",xui.LoadBitmap(File.DirAssets,"user2.png"),xui.LoadBitmap(File.DirAssets,"user2.png"))
	AS_TabMenuAdvanced1.Refresh

	'Sleep(3000)
'-Dont remove this comment below!
'	AS_TabMenuAdvanced1.GetTab(2).xTab.BadgeValue = 5
'	AS_TabMenuAdvanced1.GetTab(3).xTab.Enabled = False
	AS_TabMenuAdvanced1.Refresh
	AS_CardSlider1.LazyLoading = False

	lblAicons = Array As Char(Chr(0xE84F), Chr(0xE0B9),Chr(0xE834), Chr(0xE14F),Chr(0xE0BE) )
	lblAheader1 = Array As String("City Ordinance","Senior Citizen","DSWD","BFP","CMISO")
	lblAheader2 = Array As String("Browse ordinances & public docs1","Browse ordinances & public docs2","Browse ordinances & public docs3","Browse ordinances & public docs4","Browse ordinances & public docs5")
	
	For i = 0 To 5 -1
		Dim xpnl As B4XView = xui.CreatePanel("")
		xpnl.SetLayoutAnimated(0,0,0,65%x,AS_CardSlider1.mBase.Height)
    
		AS_CardSlider1.AddPage(xpnl,i)
		xpnl.LoadLayout("frm_Item1")
		Log(i)
		lblcard1.Text = lblAicons(i)
		lbl1card.Text = lblAheader1(i)
		lbl2card.Text = lblAheader2(i)
    
		' Just add the Tag to identify which card this button belongs to
		btncard1.Tag = i
		btncard1.Text = "Open"
	Next
End Sub

Private Sub btncard1_Click
	Dim btn As Button = Sender
	Dim cardIndex As Int = btn.Tag
	Log("Card " & cardIndex & " clicked: " & lblAheader1(cardIndex))
    
	' Handle different cards based on index
	Select cardIndex
		Case 0
			Log("City Ordinance clicked")
			' Add your City Ordinance logic here
		Case 1
			Log("Senior Citizen clicked")
			' Add your Senior Citizen logic here
		Case 2
			Log("DSWD clicked")
			' Add your DSWD logic here
		Case 3
			Log("BFP clicked")
			' Add your BFP logic here
		Case 4
			Log("CMISO clicked")
			' Add your CMISO logic here
	End Select
End Sub

Private Sub B4XPage_Appear
	Dim jo As JavaObject
	jo.InitializeContext
	jo.RunMethodJO("getWindow", Null).RunMethod("setNavigationBarColor", Array(Colors.RGB(229,227,227)))
End Sub


Private Sub AS_TabMenuAdvanced1_TabClick (Index As Int)
	Log("TabClick: " & Index)
End Sub


Private Sub AS_CardSlider1_PageChanged(OldIndex As Int, NewIndex As Int)
	Log("Page " & (NewIndex+1) & "/" & AS_CardSlider1.size)
End Sub
