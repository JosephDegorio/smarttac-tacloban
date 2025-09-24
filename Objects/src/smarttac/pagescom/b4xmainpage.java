package smarttac.pagescom;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class b4xmainpage extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "smarttac.pagescom.b4xmainpage");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", smarttac.pagescom.b4xmainpage.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _root = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.IME _ime1 = null;
public anywheresoftware.b4a.phone.Phone.PhoneOrientation _orientation = null;
public uk.co.martinpearman.b4a.webviewextras.WebViewExtras _mywebviewextras = null;
public anywheresoftware.b4a.objects.WebViewWrapper _webview1 = null;
public smarttac.pagescom.map_page _mymap = null;
public anywheresoftware.b4a.objects.PanelWrapper _panel1 = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlbg = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlbands = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlvignette = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _ivbuilding = null;
public smarttac.pagescom.gradientmaker _gd = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnlback = null;
public smarttac.pagescom.as_textfieldadvanced _txtfield = null;
public smarttac.pagescom.as_textfieldadvanced _as_textfieldadvanced_4 = null;
public smarttac.pagescom.as_textfieldadvanced _as_textfieldadvanced_5 = null;
public smarttac.pagescom.createaccountpage _createaccountpage = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbl3 = null;
public b4a.example.dateutils _dateutils = null;
public smarttac.pagescom.main _main = null;
public smarttac.pagescom.starter _starter = null;
public smarttac.pagescom.b4xpages _b4xpages = null;
public smarttac.pagescom.b4xcollections _b4xcollections = null;
public smarttac.pagescom.xuiviewsutils _xuiviewsutils = null;
public anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _b4xpage_closerequest() throws Exception{
ResumableSub_B4XPage_CloseRequest rsub = new ResumableSub_B4XPage_CloseRequest(this);
rsub.resume(ba, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_B4XPage_CloseRequest extends BA.ResumableSub {
public ResumableSub_B4XPage_CloseRequest(smarttac.pagescom.b4xmainpage parent) {
this.parent = parent;
}
smarttac.pagescom.b4xmainpage parent;
String _pm0 = "";
int _result = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
parent.__c.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 73;BA.debugLine="Dim pm0 As String";
_pm0 = "";
 //BA.debugLineNum = 74;BA.debugLine="DateTime.DateFormat = \"yyyy\"";
parent.__c.DateTime.setDateFormat("yyyy");
 //BA.debugLineNum = 75;BA.debugLine="pm0 = DateTime.Date(DateTime.Now)";
_pm0 = parent.__c.DateTime.Date(parent.__c.DateTime.getNow());
 //BA.debugLineNum = 76;BA.debugLine="Msgbox2Async(\"Exit application?\", \"Smart Tacloban";
parent.__c.Msgbox2Async(BA.ObjectToCharSequence("Exit application?"),BA.ObjectToCharSequence("Smart Tacloban "+_pm0),"Yes","Cancel","Main page",parent.__c.LoadBitmap(parent.__c.File.getDirAssets(),"icon.png"),ba,parent.__c.False);
 //BA.debugLineNum = 77;BA.debugLine="Wait For Msgbox_Result (Result As Int)";
parent.__c.WaitFor("msgbox_result", ba, this, null);
this.state = 7;
return;
case 7:
//C
this.state = 1;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 78;BA.debugLine="If Result = DialogResponse.POSITIVE Then";
if (true) break;

case 1:
//if
this.state = 6;
if (_result==parent.__c.DialogResponse.POSITIVE) { 
this.state = 3;
}else if(_result==parent.__c.DialogResponse.NEGATIVE) { 
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 79;BA.debugLine="ExitApplication";
parent.__c.ExitApplication();
 if (true) break;

case 5:
//C
this.state = 6;
 if (true) break;

case 6:
//C
this.state = -1;
;
 //BA.debugLineNum = 83;BA.debugLine="Return False";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent.__c.False));return;};
 //BA.debugLineNum = 84;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _msgbox_result(int _result) throws Exception{
}
public String  _b4xpage_created(anywheresoftware.b4a.objects.B4XViewWrapper _root1) throws Exception{
 //BA.debugLineNum = 36;BA.debugLine="Private Sub B4XPage_Created (Root1 As B4XView)";
 //BA.debugLineNum = 37;BA.debugLine="Root = Root1";
_root = _root1;
 //BA.debugLineNum = 38;BA.debugLine="Root.LoadLayout(\"MainPage2\")";
_root.LoadLayout("MainPage2",ba);
 //BA.debugLineNum = 39;BA.debugLine="AS_TextFieldAdvanced_4.LeadingIcon.Icon = xui.Loa";
_as_textfieldadvanced_4._getleadingicon /*smarttac.pagescom.as_textfieldadvanced._astextfieldadvanced_leadingicon*/ ().Icon /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/  = _xui.LoadBitmap(__c.File.getDirAssets(),"email.png");
 //BA.debugLineNum = 40;BA.debugLine="AS_TextFieldAdvanced_5.LeadingIcon.Icon = xui.Loa";
_as_textfieldadvanced_5._getleadingicon /*smarttac.pagescom.as_textfieldadvanced._astextfieldadvanced_leadingicon*/ ().Icon /*anywheresoftware.b4a.objects.B4XViewWrapper.B4XBitmapWrapper*/  = _xui.LoadBitmap(__c.File.getDirAssets(),"lock.png");
 //BA.debugLineNum = 41;BA.debugLine="gd.Initialize";
_gd._initialize /*String*/ (ba);
 //BA.debugLineNum = 42;BA.debugLine="gd.SetGradient(pnlback, \"TOP_BOTTOM\", Array(0xFF0";
_gd._setgradient /*String*/ ((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_pnlback.getObject())),"TOP_BOTTOM",anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(((int)0xff003ba5)),(Object)(((int)0xff37517e))}));
 //BA.debugLineNum = 44;BA.debugLine="AS_TextFieldAdvanced_4.LeftGap = 0";
_as_textfieldadvanced_4._setleftgap /*float*/ ((float) (0));
 //BA.debugLineNum = 45;BA.debugLine="AS_TextFieldAdvanced_4.Refresh";
_as_textfieldadvanced_4._refresh /*String*/ ();
 //BA.debugLineNum = 46;BA.debugLine="AS_TextFieldAdvanced_5.LeftGap = 0";
_as_textfieldadvanced_5._setleftgap /*float*/ ((float) (0));
 //BA.debugLineNum = 47;BA.debugLine="AS_TextFieldAdvanced_5.Refresh";
_as_textfieldadvanced_5._refresh /*String*/ ();
 //BA.debugLineNum = 48;BA.debugLine="createaccountpage.Initialize";
_createaccountpage._initialize /*Object*/ (ba);
 //BA.debugLineNum = 49;BA.debugLine="B4XPages.AddPage(\"CreateAccountPage\",createaccoun";
_b4xpages._addpage /*String*/ (ba,"CreateAccountPage",(Object)(_createaccountpage));
 //BA.debugLineNum = 50;BA.debugLine="End Sub";
return "";
}
public void  _b4xpage_keypress(int _keycode) throws Exception{
ResumableSub_B4XPage_KeyPress rsub = new ResumableSub_B4XPage_KeyPress(this,_keycode);
rsub.resume(ba, null);
}
public static class ResumableSub_B4XPage_KeyPress extends BA.ResumableSub {
public ResumableSub_B4XPage_KeyPress(smarttac.pagescom.b4xmainpage parent,int _keycode) {
this.parent = parent;
this._keycode = _keycode;
}
smarttac.pagescom.b4xmainpage parent;
int _keycode;
String _pm0 = "";
String _pm1 = "";
int _result = 0;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 54;BA.debugLine="If KeyCode = KeyCodes.KEYCODE_BACK Then";
if (true) break;

case 1:
//if
this.state = 10;
if (_keycode==parent.__c.KeyCodes.KEYCODE_BACK) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 55;BA.debugLine="Dim pm0,pm1 As String";
_pm0 = "";
_pm1 = "";
 //BA.debugLineNum = 56;BA.debugLine="DateTime.DateFormat = \"yyyy\"";
parent.__c.DateTime.setDateFormat("yyyy");
 //BA.debugLineNum = 57;BA.debugLine="pm0 = DateTime.Date(DateTime.Now)";
_pm0 = parent.__c.DateTime.Date(parent.__c.DateTime.getNow());
 //BA.debugLineNum = 58;BA.debugLine="Log(KeyCode)";
parent.__c.LogImpl("7917509",BA.NumberToString(_keycode),0);
 //BA.debugLineNum = 59;BA.debugLine="Msgbox2Async(\"Exit application?\", \"eBoss \" & pm0";
parent.__c.Msgbox2Async(BA.ObjectToCharSequence("Exit application?"),BA.ObjectToCharSequence("eBoss "+_pm0),"Yes","Cancel","Main page",parent.__c.LoadBitmap(parent.__c.File.getDirAssets(),"icon.png"),ba,parent.__c.False);
 //BA.debugLineNum = 60;BA.debugLine="Wait For Msgbox_Result (Result As Int)";
parent.__c.WaitFor("msgbox_result", ba, this, null);
this.state = 11;
return;
case 11:
//C
this.state = 4;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 61;BA.debugLine="If Result = DialogResponse.POSITIVE Then";
if (true) break;

case 4:
//if
this.state = 9;
if (_result==parent.__c.DialogResponse.POSITIVE) { 
this.state = 6;
}else if(_result==parent.__c.DialogResponse.NEGATIVE) { 
this.state = 8;
}if (true) break;

case 6:
//C
this.state = 9;
 //BA.debugLineNum = 62;BA.debugLine="ExitApplication";
parent.__c.ExitApplication();
 if (true) break;

case 8:
//C
this.state = 9;
 if (true) break;

case 9:
//C
this.state = 10;
;
 if (true) break;

case 10:
//C
this.state = -1;
;
 //BA.debugLineNum = 69;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 8;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 9;BA.debugLine="Private Root As B4XView";
_root = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 11;BA.debugLine="Private ime1 As IME";
_ime1 = new anywheresoftware.b4a.objects.IME();
 //BA.debugLineNum = 12;BA.debugLine="Private orientation As PhoneOrientation";
_orientation = new anywheresoftware.b4a.phone.Phone.PhoneOrientation();
 //BA.debugLineNum = 13;BA.debugLine="Dim MyWebViewExtras As WebViewExtras";
_mywebviewextras = new uk.co.martinpearman.b4a.webviewextras.WebViewExtras();
 //BA.debugLineNum = 14;BA.debugLine="Private WebView1 As WebView";
_webview1 = new anywheresoftware.b4a.objects.WebViewWrapper();
 //BA.debugLineNum = 16;BA.debugLine="Public Mymap As map_page";
_mymap = new smarttac.pagescom.map_page();
 //BA.debugLineNum = 17;BA.debugLine="Private Panel1 As Panel";
_panel1 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 18;BA.debugLine="Private Pnlbg As Panel";
_pnlbg = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 19;BA.debugLine="Private pnlBands As Panel";
_pnlbands = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 20;BA.debugLine="Private pnlVignette As Panel";
_pnlvignette = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 21;BA.debugLine="Private ivBuilding As ImageView";
_ivbuilding = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 22;BA.debugLine="Dim gd As GradientMaker";
_gd = new smarttac.pagescom.gradientmaker();
 //BA.debugLineNum = 23;BA.debugLine="Dim pnlback As Panel";
_pnlback = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 24;BA.debugLine="Private txtField As AS_TextFieldAdvanced";
_txtfield = new smarttac.pagescom.as_textfieldadvanced();
 //BA.debugLineNum = 25;BA.debugLine="Private AS_TextFieldAdvanced_4 As AS_TextFieldAdv";
_as_textfieldadvanced_4 = new smarttac.pagescom.as_textfieldadvanced();
 //BA.debugLineNum = 26;BA.debugLine="Private AS_TextFieldAdvanced_5 As AS_TextFieldAdv";
_as_textfieldadvanced_5 = new smarttac.pagescom.as_textfieldadvanced();
 //BA.debugLineNum = 27;BA.debugLine="Public createaccountpage As createAccountPage";
_createaccountpage = new smarttac.pagescom.createaccountpage();
 //BA.debugLineNum = 28;BA.debugLine="Private lbl3 As Label";
_lbl3 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 29;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.keywords.LayoutValues  _getrealsize() throws Exception{
anywheresoftware.b4a.keywords.LayoutValues _lv = null;
anywheresoftware.b4a.phone.Phone _p = null;
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _display = null;
anywheresoftware.b4j.object.JavaObject _point = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.RectWrapper _r = null;
anywheresoftware.b4j.object.JavaObject _windowvisibledisplayframe = null;
 //BA.debugLineNum = 88;BA.debugLine="Sub GetRealSize As LayoutValues";
 //BA.debugLineNum = 89;BA.debugLine="Dim lv As LayoutValues";
_lv = new anywheresoftware.b4a.keywords.LayoutValues();
 //BA.debugLineNum = 90;BA.debugLine="Dim p As Phone";
_p = new anywheresoftware.b4a.phone.Phone();
 //BA.debugLineNum = 91;BA.debugLine="If p.SdkVersion >= 17 Then";
if (_p.getSdkVersion()>=17) { 
 //BA.debugLineNum = 92;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 93;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(ba);
 //BA.debugLineNum = 94;BA.debugLine="Dim display As JavaObject = ctxt.RunMethodJO(\"ge";
_display = new anywheresoftware.b4j.object.JavaObject();
_display = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethodJO("getSystemService",new Object[]{(Object)("window")}).RunMethod("getDefaultDisplay",(Object[])(__c.Null))));
 //BA.debugLineNum = 95;BA.debugLine="Dim point As JavaObject";
_point = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 96;BA.debugLine="point.InitializeNewInstance(\"android.graphics.Po";
_point.InitializeNewInstance("android.graphics.Point",(Object[])(__c.Null));
 //BA.debugLineNum = 97;BA.debugLine="display.RunMethod(\"getRealSize\", Array(point))";
_display.RunMethod("getRealSize",new Object[]{(Object)(_point.getObject())});
 //BA.debugLineNum = 98;BA.debugLine="lv.Width = point.GetField(\"x\")";
_lv.Width = (int)(BA.ObjectToNumber(_point.GetField("x")));
 //BA.debugLineNum = 99;BA.debugLine="lv.Height = point.GetField(\"y\")";
_lv.Height = (int)(BA.ObjectToNumber(_point.GetField("y")));
 //BA.debugLineNum = 103;BA.debugLine="Dim r As Rect";
_r = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.RectWrapper();
 //BA.debugLineNum = 104;BA.debugLine="r.Initialize(0,0,0,0)";
_r.Initialize((int) (0),(int) (0),(int) (0),(int) (0));
 //BA.debugLineNum = 105;BA.debugLine="Dim WindowVisibleDisplayFrame As JavaObject = ct";
_windowvisibledisplayframe = new anywheresoftware.b4j.object.JavaObject();
_windowvisibledisplayframe = _ctxt.RunMethodJO("getWindow",(Object[])(__c.Null));
 //BA.debugLineNum = 106;BA.debugLine="WindowVisibleDisplayFrame = WindowVisibleDisplay";
_windowvisibledisplayframe = _windowvisibledisplayframe.RunMethodJO("getDecorView",(Object[])(__c.Null));
 //BA.debugLineNum = 107;BA.debugLine="WindowVisibleDisplayFrame = WindowVisibleDisplay";
_windowvisibledisplayframe = _windowvisibledisplayframe.RunMethodJO("getWindowVisibleDisplayFrame",new Object[]{(Object)(_r.getObject())});
 //BA.debugLineNum = 109;BA.debugLine="If GetDeviceLayoutValues.Width > GetDeviceLayout";
if (__c.GetDeviceLayoutValues(ba).Width>__c.GetDeviceLayoutValues(ba).Height) { 
 //BA.debugLineNum = 110;BA.debugLine="lv.Width = lv.Width - r.left";
_lv.Width = (int) (_lv.Width-_r.getLeft());
 }else {
 //BA.debugLineNum = 112;BA.debugLine="lv.Height = lv.Height - r.top";
_lv.Height = (int) (_lv.Height-_r.getTop());
 };
 }else {
 //BA.debugLineNum = 116;BA.debugLine="lv.Width = 100%x";
_lv.Width = __c.PerXToCurrent((float) (100),ba);
 //BA.debugLineNum = 117;BA.debugLine="lv.Height = 100%y";
_lv.Height = __c.PerYToCurrent((float) (100),ba);
 };
 //BA.debugLineNum = 119;BA.debugLine="lv.Scale = 100dip / 100";
_lv.Scale = (float) (__c.DipToCurrent((int) (100))/(double)100);
 //BA.debugLineNum = 122;BA.debugLine="Return lv";
if (true) return _lv;
 //BA.debugLineNum = 123;BA.debugLine="End Sub";
return null;
}
public String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 31;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 33;BA.debugLine="End Sub";
return "";
}
public String  _lbl3_click() throws Exception{
 //BA.debugLineNum = 131;BA.debugLine="Private Sub lbl3_Click";
 //BA.debugLineNum = 132;BA.debugLine="B4XPages.ShowPage(\"CreateAccountPage\")";
_b4xpages._showpage /*String*/ (ba,"CreateAccountPage");
 //BA.debugLineNum = 133;BA.debugLine="End Sub";
return "";
}
public String  _webview1_pagefinished(String _url) throws Exception{
 //BA.debugLineNum = 125;BA.debugLine="Private Sub WebView1_PageFinished (Url As String)";
 //BA.debugLineNum = 126;BA.debugLine="ProgressDialogHide";
__c.ProgressDialogHide();
 //BA.debugLineNum = 127;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "B4XPAGE_CREATED"))
	return _b4xpage_created((anywheresoftware.b4a.objects.B4XViewWrapper) args[0]);
return BA.SubDelegator.SubNotFound;
}
}
