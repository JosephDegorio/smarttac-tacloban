package smarttac.pagescom;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class loginpage extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "smarttac.pagescom.loginpage");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", smarttac.pagescom.loginpage.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _root = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.EditTextWrapper _txtemail = null;
public anywheresoftware.b4a.objects.EditTextWrapper _txtpassword = null;
public anywheresoftware.b4a.objects.ButtonWrapper _btnsignin = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblcreateaccount = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _imgpasswordtoggle = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbltitle = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblsubtitle = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblcopyright1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblcopyright2 = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _imglogo = null;
public boolean _ispasswordvisible = false;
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
public ResumableSub_B4XPage_CloseRequest(smarttac.pagescom.loginpage parent) {
this.parent = parent;
}
smarttac.pagescom.loginpage parent;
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
 //BA.debugLineNum = 113;BA.debugLine="Dim pm0 As String";
_pm0 = "";
 //BA.debugLineNum = 114;BA.debugLine="DateTime.DateFormat = \"yyyy\"";
parent.__c.DateTime.setDateFormat("yyyy");
 //BA.debugLineNum = 115;BA.debugLine="pm0 = DateTime.Date(DateTime.Now)";
_pm0 = parent.__c.DateTime.Date(parent.__c.DateTime.getNow());
 //BA.debugLineNum = 116;BA.debugLine="Msgbox2Async(\"Exit application?\", \"Smart Tacloban";
parent.__c.Msgbox2Async(BA.ObjectToCharSequence("Exit application?"),BA.ObjectToCharSequence("Smart Tacloban "+_pm0),"Yes","Cancel","Main page",parent.__c.LoadBitmap(parent.__c.File.getDirAssets(),"icon.png"),ba,parent.__c.False);
 //BA.debugLineNum = 117;BA.debugLine="Wait For Msgbox_Result (Result As Int)";
parent.__c.WaitFor("msgbox_result", ba, this, null);
this.state = 5;
return;
case 5:
//C
this.state = 1;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 118;BA.debugLine="If Result = DialogResponse.POSITIVE Then";
if (true) break;

case 1:
//if
this.state = 4;
if (_result==parent.__c.DialogResponse.POSITIVE) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 119;BA.debugLine="ExitApplication";
parent.__c.ExitApplication();
 if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 121;BA.debugLine="Return False";
if (true) {
parent.__c.ReturnFromResumableSub(this,(Object)(parent.__c.False));return;};
 //BA.debugLineNum = 122;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _msgbox_result(int _result) throws Exception{
}
public String  _b4xpage_created(anywheresoftware.b4a.objects.B4XViewWrapper _root1) throws Exception{
 //BA.debugLineNum = 27;BA.debugLine="Private Sub B4XPage_Created (Root1 As B4XView)";
 //BA.debugLineNum = 28;BA.debugLine="Root = Root1";
_root = _root1;
 //BA.debugLineNum = 29;BA.debugLine="Root.LoadLayout(\"loginpage\")";
_root.LoadLayout("loginpage",ba);
 //BA.debugLineNum = 32;BA.debugLine="imgPasswordToggle.Tag = txtPassword";
_imgpasswordtoggle.setTag((Object)(_txtpassword.getObject()));
 //BA.debugLineNum = 35;BA.debugLine="btnSignIn.Tag = Me";
_btnsignin.setTag(this);
 //BA.debugLineNum = 36;BA.debugLine="lblCreateAccount.Tag = Me";
_lblcreateaccount.setTag(this);
 //BA.debugLineNum = 39;BA.debugLine="SetupUI";
_setupui();
 //BA.debugLineNum = 40;BA.debugLine="End Sub";
return "";
}
public void  _btnsignin_click() throws Exception{
ResumableSub_btnSignIn_Click rsub = new ResumableSub_btnSignIn_Click(this);
rsub.resume(ba, null);
}
public static class ResumableSub_btnSignIn_Click extends BA.ResumableSub {
public ResumableSub_btnSignIn_Click(smarttac.pagescom.loginpage parent) {
this.parent = parent;
}
smarttac.pagescom.loginpage parent;
String _email = "";
String _password = "";

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 65;BA.debugLine="Dim email As String = txtEmail.Text.Trim";
_email = parent._txtemail.getText().trim();
 //BA.debugLineNum = 66;BA.debugLine="Dim password As String = txtPassword.Text.Trim";
_password = parent._txtpassword.getText().trim();
 //BA.debugLineNum = 68;BA.debugLine="If email.Length = 0 Then";
if (true) break;

case 1:
//if
this.state = 4;
if (_email.length()==0) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 69;BA.debugLine="ToastMessageShow(\"Please enter your email\", Fals";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence("Please enter your email"),parent.__c.False);
 //BA.debugLineNum = 70;BA.debugLine="Return";
if (true) return ;
 if (true) break;
;
 //BA.debugLineNum = 73;BA.debugLine="If password.Length = 0 Then";

case 4:
//if
this.state = 7;
if (_password.length()==0) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 74;BA.debugLine="ToastMessageShow(\"Please enter your password\", F";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence("Please enter your password"),parent.__c.False);
 //BA.debugLineNum = 75;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 7:
//C
this.state = -1;
;
 //BA.debugLineNum = 79;BA.debugLine="ProgressDialogShow(\"Signing in...\")";
parent.__c.ProgressDialogShow(ba,BA.ObjectToCharSequence("Signing in..."));
 //BA.debugLineNum = 82;BA.debugLine="Sleep(1000)";
parent.__c.Sleep(ba,this,(int) (1000));
this.state = 8;
return;
case 8:
//C
this.state = -1;
;
 //BA.debugLineNum = 83;BA.debugLine="ProgressDialogHide";
parent.__c.ProgressDialogHide();
 //BA.debugLineNum = 86;BA.debugLine="ToastMessageShow(\"Login successful!\", False)";
parent.__c.ToastMessageShow(BA.ObjectToCharSequence("Login successful!"),parent.__c.False);
 //BA.debugLineNum = 89;BA.debugLine="B4XPages.ShowPage(\"MainPage\")";
parent._b4xpages._showpage /*String*/ (ba,"MainPage");
 //BA.debugLineNum = 90;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 6;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 7;BA.debugLine="Private Root As B4XView";
_root = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 8;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 9;BA.debugLine="Private txtEmail As EditText";
_txtemail = new anywheresoftware.b4a.objects.EditTextWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Private txtPassword As EditText";
_txtpassword = new anywheresoftware.b4a.objects.EditTextWrapper();
 //BA.debugLineNum = 11;BA.debugLine="Private btnSignIn As Button";
_btnsignin = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 12;BA.debugLine="Private lblCreateAccount As Label";
_lblcreateaccount = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 13;BA.debugLine="Private imgPasswordToggle As ImageView";
_imgpasswordtoggle = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 14;BA.debugLine="Private lblTitle As Label";
_lbltitle = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 15;BA.debugLine="Private lblSubtitle As Label";
_lblsubtitle = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 16;BA.debugLine="Private lblCopyright1 As Label";
_lblcopyright1 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 17;BA.debugLine="Private lblCopyright2 As Label";
_lblcopyright2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 18;BA.debugLine="Private imgLogo As ImageView";
_imglogo = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 19;BA.debugLine="Private isPasswordVisible As Boolean = False";
_ispasswordvisible = __c.False;
 //BA.debugLineNum = 20;BA.debugLine="End Sub";
return "";
}
public String  _imgpasswordtoggle_click() throws Exception{
anywheresoftware.b4a.objects.EditTextWrapper _et = null;
 //BA.debugLineNum = 97;BA.debugLine="Private Sub imgPasswordToggle_Click";
 //BA.debugLineNum = 99;BA.debugLine="Dim et As EditText = imgPasswordToggle.Tag";
_et = new anywheresoftware.b4a.objects.EditTextWrapper();
_et = (anywheresoftware.b4a.objects.EditTextWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.EditTextWrapper(), (android.widget.EditText)(_imgpasswordtoggle.getTag()));
 //BA.debugLineNum = 101;BA.debugLine="If isPasswordVisible Then";
if (_ispasswordvisible) { 
 //BA.debugLineNum = 102;BA.debugLine="et.InputType = 0x00000091 'TYPE_TEXT_VARIATION_P";
_et.setInputType(((int)0x00000091));
 //BA.debugLineNum = 103;BA.debugLine="isPasswordVisible = False";
_ispasswordvisible = __c.False;
 }else {
 //BA.debugLineNum = 105;BA.debugLine="et.InputType = 0x00000001 'TYPE_TEXT";
_et.setInputType(((int)0x00000001));
 //BA.debugLineNum = 106;BA.debugLine="isPasswordVisible = True";
_ispasswordvisible = __c.True;
 };
 //BA.debugLineNum = 108;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 22;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 24;BA.debugLine="End Sub";
return "";
}
public String  _lblcreateaccount_click() throws Exception{
 //BA.debugLineNum = 92;BA.debugLine="Sub lblCreateAccount_Click";
 //BA.debugLineNum = 94;BA.debugLine="ToastMessageShow(\"Create account functionality wi";
__c.ToastMessageShow(BA.ObjectToCharSequence("Create account functionality will be implemented"),__c.False);
 //BA.debugLineNum = 95;BA.debugLine="End Sub";
return "";
}
public String  _setupui() throws Exception{
 //BA.debugLineNum = 42;BA.debugLine="Private Sub SetupUI";
 //BA.debugLineNum = 44;BA.debugLine="Root.Color = xui.Color_Blue";
_root.setColor(_xui.Color_Blue);
 //BA.debugLineNum = 47;BA.debugLine="imgPasswordToggle.Tag = txtPassword";
_imgpasswordtoggle.setTag((Object)(_txtpassword.getObject()));
 //BA.debugLineNum = 50;BA.debugLine="lblTitle.TextColor = xui.Color_White";
_lbltitle.setTextColor(_xui.Color_White);
 //BA.debugLineNum = 51;BA.debugLine="lblSubtitle.TextColor = xui.Color_White";
_lblsubtitle.setTextColor(_xui.Color_White);
 //BA.debugLineNum = 52;BA.debugLine="lblCopyright1.TextColor = xui.Color_White";
_lblcopyright1.setTextColor(_xui.Color_White);
 //BA.debugLineNum = 53;BA.debugLine="lblCopyright2.TextColor = xui.Color_White";
_lblcopyright2.setTextColor(_xui.Color_White);
 //BA.debugLineNum = 56;BA.debugLine="txtEmail.TextColor = xui.Color_Black";
_txtemail.setTextColor(_xui.Color_Black);
 //BA.debugLineNum = 57;BA.debugLine="txtPassword.TextColor = xui.Color_Black";
_txtpassword.setTextColor(_xui.Color_Black);
 //BA.debugLineNum = 60;BA.debugLine="btnSignIn.TextColor = xui.Color_Blue";
_btnsignin.setTextColor(_xui.Color_Blue);
 //BA.debugLineNum = 61;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "B4XPAGE_CREATED"))
	return _b4xpage_created((anywheresoftware.b4a.objects.B4XViewWrapper) args[0]);
return BA.SubDelegator.SubNotFound;
}
}
