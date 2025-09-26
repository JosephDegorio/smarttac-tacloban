package smarttac.pagescom;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class accountpage extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "smarttac.pagescom.accountpage");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", smarttac.pagescom.accountpage.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _root = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblheader1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblaccountname = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblemailaccnt = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnl1 = null;
public smarttac.pagescom.as_tabmenuadvanced _as_tabmenuadvanced1 = null;
public anywheresoftware.b4a.objects.ButtonWrapper _btnemailsend = null;
public anywheresoftware.b4a.objects.ButtonWrapper _btnsignout = null;
public b4a.example.dateutils _dateutils = null;
public smarttac.pagescom.main _main = null;
public smarttac.pagescom.starter _starter = null;
public smarttac.pagescom.b4xpages _b4xpages = null;
public smarttac.pagescom.b4xcollections _b4xcollections = null;
public smarttac.pagescom.xuiviewsutils _xuiviewsutils = null;
public String  _as_tabmenuadvanced1_tabclick(int _index) throws Exception{
 //BA.debugLineNum = 42;BA.debugLine="Private Sub AS_TabMenuAdvanced1_TabClick (Index As";
 //BA.debugLineNum = 43;BA.debugLine="Log(\"TabClick: \" & Index)";
__c.LogImpl("250724865","TabClick: "+BA.NumberToString(_index),0);
 //BA.debugLineNum = 44;BA.debugLine="If Index = 0 Then ' home";
if (_index==0) { 
 //BA.debugLineNum = 45;BA.debugLine="B4XPages.ShowPage(\"MainPageeboss\")";
_b4xpages._showpage /*String*/ (ba,"MainPageeboss");
 }else if(_index==1) { 
 //BA.debugLineNum = 47;BA.debugLine="B4XPages.ShowPage(\"NewsUpdatePage\")";
_b4xpages._showpage /*String*/ (ba,"NewsUpdatePage");
 }else if(_index==2) { 
 //BA.debugLineNum = 49;BA.debugLine="B4XPages.ShowPage(\"ReportPage\")";
_b4xpages._showpage /*String*/ (ba,"ReportPage");
 }else if(_index==3) { 
 //BA.debugLineNum = 51;BA.debugLine="B4XPages.ShowPage(\"TheHistoryPage\")";
_b4xpages._showpage /*String*/ (ba,"TheHistoryPage");
 }else if(_index==4) { 
 //BA.debugLineNum = 53;BA.debugLine="B4XPages.ShowPage(\"AccountPage\")";
_b4xpages._showpage /*String*/ (ba,"AccountPage");
 };
 //BA.debugLineNum = 56;BA.debugLine="End Sub";
return "";
}
public String  _b4xpage_appear() throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 32;BA.debugLine="Private Sub B4XPage_Appear";
 //BA.debugLineNum = 34;BA.debugLine="AS_TabMenuAdvanced1.Index = 4";
_as_tabmenuadvanced1._setindex /*int*/ ((int) (4));
 //BA.debugLineNum = 35;BA.debugLine="AS_TabMenuAdvanced1.Refresh";
_as_tabmenuadvanced1._refresh /*String*/ ();
 //BA.debugLineNum = 36;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 37;BA.debugLine="jo.InitializeContext";
_jo.InitializeContext(ba);
 //BA.debugLineNum = 38;BA.debugLine="jo.RunMethodJO(\"getWindow\", Null).RunMethod(\"setN";
_jo.RunMethodJO("getWindow",(Object[])(__c.Null)).RunMethod("setNavigationBarColor",new Object[]{(Object)(__c.Colors.RGB((int) (229),(int) (227),(int) (227)))});
 //BA.debugLineNum = 39;BA.debugLine="End Sub";
return "";
}
public String  _b4xpage_created(anywheresoftware.b4a.objects.B4XViewWrapper _root1) throws Exception{
 //BA.debugLineNum = 19;BA.debugLine="Private Sub B4XPage_Created (Root1 As B4XView)";
 //BA.debugLineNum = 20;BA.debugLine="Root = Root1";
_root = _root1;
 //BA.debugLineNum = 22;BA.debugLine="Root.LoadLayout(\"logoutaccountpage\")";
_root.LoadLayout("logoutaccountpage",ba);
 //BA.debugLineNum = 24;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Home\",xui.LoadBitmap(";
_as_tabmenuadvanced1._addtab /*String*/ ("Home",_xui.LoadBitmap(__c.File.getDirAssets(),"homeena.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"homedis.png"));
 //BA.debugLineNum = 25;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"News\",xui.LoadBitmap(";
_as_tabmenuadvanced1._addtab /*String*/ ("News",_xui.LoadBitmap(__c.File.getDirAssets(),"newsena.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"newsdis.png"));
 //BA.debugLineNum = 26;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Email\",xui.LoadBitmap";
_as_tabmenuadvanced1._addtab /*String*/ ("Email",_xui.LoadBitmap(__c.File.getDirAssets(),"emailena.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"emaildis.png"));
 //BA.debugLineNum = 27;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"History\",xui.LoadBitm";
_as_tabmenuadvanced1._addtab /*String*/ ("History",_xui.LoadBitmap(__c.File.getDirAssets(),"hist2.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"hist2.png"));
 //BA.debugLineNum = 28;BA.debugLine="AS_TabMenuAdvanced1.AddTab(\"Account\",xui.LoadBitm";
_as_tabmenuadvanced1._addtab /*String*/ ("Account",_xui.LoadBitmap(__c.File.getDirAssets(),"user2.png"),_xui.LoadBitmap(__c.File.getDirAssets(),"user2.png"));
 //BA.debugLineNum = 30;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Private Root As B4XView 'ignore";
_root = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 3;BA.debugLine="Private xui As XUI 'ignore";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 4;BA.debugLine="Private lblheader1 As Label";
_lblheader1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 5;BA.debugLine="Private lblaccountname As Label";
_lblaccountname = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 6;BA.debugLine="Private lblemailaccnt As Label";
_lblemailaccnt = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 7;BA.debugLine="Private pnl1 As Panel";
_pnl1 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 8;BA.debugLine="Private AS_TabMenuAdvanced1 As AS_TabMenuAdvanced";
_as_tabmenuadvanced1 = new smarttac.pagescom.as_tabmenuadvanced();
 //BA.debugLineNum = 9;BA.debugLine="Private btnemailsend As Button";
_btnemailsend = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Private btnsignout As Button";
_btnsignout = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 11;BA.debugLine="End Sub";
return "";
}
public Object  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 14;BA.debugLine="Public Sub Initialize As Object";
 //BA.debugLineNum = 15;BA.debugLine="Return Me";
if (true) return this;
 //BA.debugLineNum = 16;BA.debugLine="End Sub";
return null;
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "B4XPAGE_CREATED"))
	return _b4xpage_created((anywheresoftware.b4a.objects.B4XViewWrapper) args[0]);
return BA.SubDelegator.SubNotFound;
}
}
