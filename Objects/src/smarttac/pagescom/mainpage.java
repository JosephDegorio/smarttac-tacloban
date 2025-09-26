package smarttac.pagescom;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class mainpage extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "smarttac.pagescom.mainpage");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", smarttac.pagescom.mainpage.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _root = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.PanelWrapper _mpnl1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblheader1 = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _imglogo = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblheader2 = null;
public anywheresoftware.b4a.objects.PanelWrapper _mpnl2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblprofile = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbl12 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbl13 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblnotify = null;
public anywheresoftware.b4a.objects.PanelWrapper _mpnl3 = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlc1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _label1lblbp = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblbp = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblbp1 = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlc2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblsp1 = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlc3 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblrpt = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblrpt1 = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlc4 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblhc = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblhc1 = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _imgleaders = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblmessageto = null;
public anywheresoftware.b4a.objects.ButtonWrapper _btnreadmessage = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblfastertacloban = null;
public smarttac.pagescom.as_tabmenuadvanced _as_tabmenuadvanced1 = null;
public anywheresoftware.b4a.objects.PanelWrapper _mpnl5 = null;
public smarttac.pagescom.as_cardslider _as_cardslider1 = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlcard1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbllinks = null;
public char[] _lblaicons = null;
public String[] _lblaheader1 = null;
public String[] _lblaheader2 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblcard1 = null;
public anywheresoftware.b4a.objects.ButtonWrapper _btncard1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbl1card = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbl2card = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _imagnpc = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblnpcheader = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblnpcheader2 = null;
public anywheresoftware.b4a.objects.CSBuilder _cs = null;
public b4a.example.dateutils _dateutils = null;
public smarttac.pagescom.main _main = null;
public smarttac.pagescom.starter _starter = null;
public smarttac.pagescom.b4xpages _b4xpages = null;
public smarttac.pagescom.b4xcollections _b4xcollections = null;
public smarttac.pagescom.xuiviewsutils _xuiviewsutils = null;
public String  _as_cardslider1_pagechanged(int _oldindex,int _newindex) throws Exception{
 //BA.debugLineNum = 160;BA.debugLine="Private Sub AS_CardSlider1_PageChanged(OldIndex As";
 //BA.debugLineNum = 161;BA.debugLine="Log(\"Page \" & (NewIndex+1) & \"/\" & AS_CardSlider1";
__c.LogImpl("249676289","Page "+BA.NumberToString((_newindex+1))+"/"+BA.NumberToString(_as_cardslider1._getsize /*int*/ ()),0);
 //BA.debugLineNum = 162;BA.debugLine="End Sub";
return "";
}
public String  _as_tabmenuadvanced1_tabclick(int _index) throws Exception{
 //BA.debugLineNum = 143;BA.debugLine="Private Sub AS_TabMenuAdvanced1_TabClick (Index As";
 //BA.debugLineNum = 144;BA.debugLine="Log(\"TabClick: \" & Index)";
__c.LogImpl("23145729","TabClick: "+BA.NumberToString(_index),0);
 //BA.debugLineNum = 145;BA.debugLine="If Index = 0 Then ' home";
if (_index==0) { 
 //BA.debugLineNum = 146;BA.debugLine="B4XPages.ShowPage(\"MainPageeboss\")";
_b4xpages._showpage /*String*/ (ba,"MainPageeboss");
 }else if(_index==1) { 
 //BA.debugLineNum = 148;BA.debugLine="B4XPages.ShowPage(\"NewsUpdatePage\")";
_b4xpages._showpage /*String*/ (ba,"NewsUpdatePage");
 }else if(_index==2) { 
 //BA.debugLineNum = 150;BA.debugLine="B4XPages.ShowPage(\"ReportPage\")";
_b4xpages._showpage /*String*/ (ba,"ReportPage");
 }else if(_index==3) { 
 //BA.debugLineNum = 152;BA.debugLine="B4XPages.ShowPage(\"TheHistoryPage\")";
_b4xpages._showpage /*String*/ (ba,"TheHistoryPage");
 }else if(_index==4) { 
 //BA.debugLineNum = 154;BA.debugLine="B4XPages.ShowPage(\"AccountPage\")";
_b4xpages._showpage /*String*/ (ba,"AccountPage");
 };
 //BA.debugLineNum = 157;BA.debugLine="End Sub";
return "";
}
public String  _b4xpage_appear() throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 133;BA.debugLine="Private Sub B4XPage_Appear";
 //BA.debugLineNum = 135;BA.debugLine="AS_TabMenuAdvanced1.Index = 0";
_as_tabmenuadvanced1._setindex /*int*/ ((int) (0));
 //BA.debugLineNum = 136;BA.debugLine="AS_TabMenuAdvanced1.Refresh";
_as_tabmenuadvanced1._refresh /*String*/ ();
 //BA.debugLineNum = 137;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 138;BA.debugLine="jo.InitializeContext";
_jo.InitializeContext(ba);
 //BA.debugLineNum = 139;BA.debugLine="jo.RunMethodJO(\"getWindow\", Null).RunMethod(\"setN";
_jo.RunMethodJO("getWindow",(Object[])(__c.Null)).RunMethod("setNavigationBarColor",new Object[]{(Object)(__c.Colors.RGB((int) (229),(int) (227),(int) (227)))});
 //BA.debugLineNum = 140;BA.debugLine="End Sub";
return "";
}
public String  _b4xpage_created(anywheresoftware.b4a.objects.B4XViewWrapper _root1) throws Exception{
int _i = 0;
anywheresoftware.b4a.objects.B4XViewWrapper _xpnl = null;
 //BA.debugLineNum = 57;BA.debugLine="Private Sub B4XPage_Created (Root1 As B4XView)";
 //BA.debugLineNum = 58;BA.debugLine="Root = Root1";
_root = _root1;
 //BA.debugLineNum = 59;BA.debugLine="Root.LoadLayout(\"mainPageeBoss\")";
_root.LoadLayout("mainPageeBoss",ba);
 //BA.debugLineNum = 64;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Home\",xui.LoadBitmap(";
_as_tabmenuadvanced1._addtab /*String*/ ("Home",_xui.LoadBitmap(__c.File.getDirAssets(),"homeena.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"homedis.png"));
 //BA.debugLineNum = 65;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"News\",xui.LoadBitmap(";
_as_tabmenuadvanced1._addtab /*String*/ ("News",_xui.LoadBitmap(__c.File.getDirAssets(),"newsena.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"newsdis.png"));
 //BA.debugLineNum = 66;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Email\",xui.LoadBitmap";
_as_tabmenuadvanced1._addtab /*String*/ ("Email",_xui.LoadBitmap(__c.File.getDirAssets(),"emailena.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"emaildis.png"));
 //BA.debugLineNum = 67;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"History\",xui.LoadBitm";
_as_tabmenuadvanced1._addtab /*String*/ ("History",_xui.LoadBitmap(__c.File.getDirAssets(),"hist2.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"hist2.png"));
 //BA.debugLineNum = 68;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Account\",xui.LoadBitm";
_as_tabmenuadvanced1._addtab /*String*/ ("Account",_xui.LoadBitmap(__c.File.getDirAssets(),"user2.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"user2.png"));
 //BA.debugLineNum = 69;BA.debugLine="AS_TabMenuAdvanced1.Refresh";
_as_tabmenuadvanced1._refresh /*String*/ ();
 //BA.debugLineNum = 75;BA.debugLine="AS_TabMenuAdvanced1.Refresh";
_as_tabmenuadvanced1._refresh /*String*/ ();
 //BA.debugLineNum = 76;BA.debugLine="AS_CardSlider1.LazyLoading = False";
_as_cardslider1._setlazyloading(__c.False);
 //BA.debugLineNum = 78;BA.debugLine="lblAicons = Array As Char(Chr(0xE84F), Chr(0xE0B9";
_lblaicons = new char[]{__c.Chr(((int)0xe84f)),__c.Chr(((int)0xe0b9)),__c.Chr(((int)0xe834)),__c.Chr(((int)0xe14f)),__c.Chr(((int)0xe0be))};
 //BA.debugLineNum = 79;BA.debugLine="lblAheader1 = Array As String(\"City Ordinance\",\"S";
_lblaheader1 = new String[]{"City Ordinance","Senior Citizen","DSWD","BFP","CMISO"};
 //BA.debugLineNum = 80;BA.debugLine="lblAheader2 = Array As String(\"Browse ordinances";
_lblaheader2 = new String[]{"Browse ordinances & public docs1","Browse ordinances & public docs2","Browse ordinances & public docs3","Browse ordinances & public docs4","Browse ordinances & public docs5"};
 //BA.debugLineNum = 82;BA.debugLine="For i = 0 To 5 -1";
{
final int step14 = 1;
final int limit14 = (int) (5-1);
_i = (int) (0) ;
for (;_i <= limit14 ;_i = _i + step14 ) {
 //BA.debugLineNum = 83;BA.debugLine="Dim xpnl As B4XView = xui.CreatePanel(\"\")";
_xpnl = new anywheresoftware.b4a.objects.B4XViewWrapper();
_xpnl = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 84;BA.debugLine="xpnl.SetLayoutAnimated(0,0,0,65%x,AS_CardSlider1";
_xpnl.SetLayoutAnimated((int) (0),(int) (0),(int) (0),__c.PerXToCurrent((float) (65),ba),_as_cardslider1._mbase /*anywheresoftware.b4a.objects.B4XViewWrapper*/ .getHeight());
 //BA.debugLineNum = 86;BA.debugLine="AS_CardSlider1.AddPage(xpnl,i)";
_as_cardslider1._addpage /*String*/ (_xpnl,(Object)(_i));
 //BA.debugLineNum = 87;BA.debugLine="xpnl.LoadLayout(\"frm_Item1\")";
_xpnl.LoadLayout("frm_Item1",ba);
 //BA.debugLineNum = 88;BA.debugLine="Log(i)";
__c.LogImpl("23014687",BA.NumberToString(_i),0);
 //BA.debugLineNum = 89;BA.debugLine="lblcard1.Text = lblAicons(i)";
_lblcard1.setText(BA.ObjectToCharSequence(_lblaicons[_i]));
 //BA.debugLineNum = 90;BA.debugLine="lbl1card.Text = lblAheader1(i)";
_lbl1card.setText(BA.ObjectToCharSequence(_lblaheader1[_i]));
 //BA.debugLineNum = 91;BA.debugLine="lbl2card.Text = lblAheader2(i)";
_lbl2card.setText(BA.ObjectToCharSequence(_lblaheader2[_i]));
 //BA.debugLineNum = 94;BA.debugLine="btncard1.Tag = i";
_btncard1.setTag((Object)(_i));
 //BA.debugLineNum = 95;BA.debugLine="btncard1.Text = \"Open\"";
_btncard1.setText(BA.ObjectToCharSequence("Open"));
 }
};
 //BA.debugLineNum = 99;BA.debugLine="cs.Initialize.Size(12)";
_cs.Initialize().Size((int) (12));
 //BA.debugLineNum = 100;BA.debugLine="cs.Append(\"Registered with National Privacy\").App";
_cs.Append(BA.ObjectToCharSequence("Registered with National Privacy")).Append(BA.ObjectToCharSequence(__c.CRLF));
 //BA.debugLineNum = 101;BA.debugLine="cs.Append(\"Commision (NPC); Certificate of\").Appe";
_cs.Append(BA.ObjectToCharSequence("Commision (NPC); Certificate of")).Append(BA.ObjectToCharSequence(__c.CRLF));
 //BA.debugLineNum = 102;BA.debugLine="cs.Append(\"Registration and Seal. \").Append(CRLF)";
_cs.Append(BA.ObjectToCharSequence("Registration and Seal. ")).Append(BA.ObjectToCharSequence(__c.CRLF)).Pop();
 //BA.debugLineNum = 103;BA.debugLine="cs.Color(0xFF000000).Append(\"Certificaten No. PIC";
_cs.Color(((int)0xff000000)).Append(BA.ObjectToCharSequence("Certificaten No. PIC-006-812-2025"));
 //BA.debugLineNum = 104;BA.debugLine="cs.Pop";
_cs.Pop();
 //BA.debugLineNum = 105;BA.debugLine="lblnpcheader2.Text = cs";
_lblnpcheader2.setText(BA.ObjectToCharSequence(_cs.getObject()));
 //BA.debugLineNum = 106;BA.debugLine="End Sub";
return "";
}
public String  _btncard1_click() throws Exception{
anywheresoftware.b4a.objects.ButtonWrapper _btn = null;
int _cardindex = 0;
 //BA.debugLineNum = 108;BA.debugLine="Private Sub btncard1_Click";
 //BA.debugLineNum = 109;BA.debugLine="Dim btn As Button = Sender";
_btn = new anywheresoftware.b4a.objects.ButtonWrapper();
_btn = (anywheresoftware.b4a.objects.ButtonWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.ButtonWrapper(), (android.widget.Button)(__c.Sender(ba)));
 //BA.debugLineNum = 110;BA.debugLine="Dim cardIndex As Int = btn.Tag";
_cardindex = (int)(BA.ObjectToNumber(_btn.getTag()));
 //BA.debugLineNum = 111;BA.debugLine="Log(\"Card \" & cardIndex & \" clicked: \" & lblAhead";
__c.LogImpl("249741827","Card "+BA.NumberToString(_cardindex)+" clicked: "+_lblaheader1[_cardindex],0);
 //BA.debugLineNum = 114;BA.debugLine="Select cardIndex";
switch (_cardindex) {
case 0: {
 //BA.debugLineNum = 116;BA.debugLine="Log(\"City Ordinance clicked\")";
__c.LogImpl("249741832","City Ordinance clicked",0);
 break; }
case 1: {
 //BA.debugLineNum = 119;BA.debugLine="Log(\"Senior Citizen clicked\")";
__c.LogImpl("249741835","Senior Citizen clicked",0);
 break; }
case 2: {
 //BA.debugLineNum = 122;BA.debugLine="Log(\"DSWD clicked\")";
__c.LogImpl("249741838","DSWD clicked",0);
 break; }
case 3: {
 //BA.debugLineNum = 125;BA.debugLine="Log(\"BFP clicked\")";
__c.LogImpl("249741841","BFP clicked",0);
 break; }
case 4: {
 //BA.debugLineNum = 128;BA.debugLine="Log(\"CMISO clicked\")";
__c.LogImpl("249741844","CMISO clicked",0);
 break; }
}
;
 //BA.debugLineNum = 131;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Private Root As B4XView 'ignore";
_root = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 3;BA.debugLine="Private xui As XUI 'ignore";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 4;BA.debugLine="Private mpnl1 As Panel";
_mpnl1 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 5;BA.debugLine="Private lblheader1 As Label";
_lblheader1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 6;BA.debugLine="Private imgLogo As ImageView";
_imglogo = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 7;BA.debugLine="Private lblheader2 As Label";
_lblheader2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 8;BA.debugLine="Private mpnl2 As Panel";
_mpnl2 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 9;BA.debugLine="Private lblprofile As Label";
_lblprofile = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Private lbl12 As Label";
_lbl12 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 11;BA.debugLine="Private lbl13 As Label";
_lbl13 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 12;BA.debugLine="Private lblnotify As Label";
_lblnotify = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 13;BA.debugLine="Private mpnl3 As Panel";
_mpnl3 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 14;BA.debugLine="Private pnlc1 As Panel";
_pnlc1 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 15;BA.debugLine="Private Label1lblbp As Label";
_label1lblbp = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 16;BA.debugLine="Private lblbp As Label";
_lblbp = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 17;BA.debugLine="Private lblbp1 As Label";
_lblbp1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 18;BA.debugLine="Private pnlc2 As Panel";
_pnlc2 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 19;BA.debugLine="Private lblsp1 As Label";
_lblsp1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 20;BA.debugLine="Private pnlc3 As Panel";
_pnlc3 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 21;BA.debugLine="Private lblrpt As Label";
_lblrpt = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 22;BA.debugLine="Private lblrpt1 As Label";
_lblrpt1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 23;BA.debugLine="Private pnlc4 As Panel";
_pnlc4 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 24;BA.debugLine="Private lblhc As Label";
_lblhc = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 25;BA.debugLine="Private lblhc1 As Label";
_lblhc1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 26;BA.debugLine="Private imgleaders As ImageView";
_imgleaders = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 27;BA.debugLine="Private lblmessageto As Label";
_lblmessageto = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 28;BA.debugLine="Private btnreadmessage As Button";
_btnreadmessage = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 29;BA.debugLine="Private lblfastertacloban As Label";
_lblfastertacloban = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 30;BA.debugLine="Private AS_TabMenuAdvanced1 As AS_TabMenuAdvanced";
_as_tabmenuadvanced1 = new smarttac.pagescom.as_tabmenuadvanced();
 //BA.debugLineNum = 31;BA.debugLine="Private mpnl5 As Panel";
_mpnl5 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 32;BA.debugLine="Private AS_CardSlider1 As AS_CardSlider";
_as_cardslider1 = new smarttac.pagescom.as_cardslider();
 //BA.debugLineNum = 33;BA.debugLine="Private pnlcard1 As Panel";
_pnlcard1 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 34;BA.debugLine="Private lbllinks As Label";
_lbllinks = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 36;BA.debugLine="Dim lblAicons(5) As Char";
_lblaicons = new char[(int) (5)];
;
 //BA.debugLineNum = 37;BA.debugLine="Dim lblAheader1(5) As String";
_lblaheader1 = new String[(int) (5)];
java.util.Arrays.fill(_lblaheader1,"");
 //BA.debugLineNum = 38;BA.debugLine="Dim lblAheader2(5) As String";
_lblaheader2 = new String[(int) (5)];
java.util.Arrays.fill(_lblaheader2,"");
 //BA.debugLineNum = 40;BA.debugLine="Private lblcard1 As Label";
_lblcard1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 41;BA.debugLine="Private btncard1 As Button";
_btncard1 = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 42;BA.debugLine="Private lbl1card As Label";
_lbl1card = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 43;BA.debugLine="Private lbl2card As Label";
_lbl2card = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 45;BA.debugLine="Private imagnpc As ImageView";
_imagnpc = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 46;BA.debugLine="Private lblnpcheader As Label";
_lblnpcheader = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 47;BA.debugLine="Private lblnpcheader2 As Label";
_lblnpcheader2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 48;BA.debugLine="Dim cs As CSBuilder";
_cs = new anywheresoftware.b4a.objects.CSBuilder();
 //BA.debugLineNum = 49;BA.debugLine="End Sub";
return "";
}
public Object  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 52;BA.debugLine="Public Sub Initialize As Object";
 //BA.debugLineNum = 53;BA.debugLine="Return Me";
if (true) return this;
 //BA.debugLineNum = 54;BA.debugLine="End Sub";
return null;
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "B4XPAGE_CREATED"))
	return _b4xpage_created((anywheresoftware.b4a.objects.B4XViewWrapper) args[0]);
return BA.SubDelegator.SubNotFound;
}
}
