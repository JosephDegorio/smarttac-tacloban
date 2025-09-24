package smarttac.pagescom;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class createaccountpage extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "smarttac.pagescom.createaccountpage");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", smarttac.pagescom.createaccountpage.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public smarttac.pagescom.gradientmaker _gd = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _root = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public b4a.example3.customlistview _clv1 = null;
public anywheresoftware.b4a.objects.LabelWrapper _lbl = null;
public anywheresoftware.b4a.objects.PanelWrapper _pnl11 = null;
public String[] _userinfo = null;
public smarttac.pagescom.as_textfieldadvanced _txtfield = null;
public anywheresoftware.b4a.objects.SpinnerWrapper _spngender = null;
public anywheresoftware.b4a.objects.SpinnerWrapper _spncivilstatus = null;
public anywheresoftware.b4a.objects.SpinnerWrapper _spnnationality = null;
public smarttac.pagescom.as_textfieldadvanced _txtfirstname = null;
public smarttac.pagescom.as_textfieldadvanced _txtlastname = null;
public smarttac.pagescom.as_textfieldadvanced _txtbirthday = null;
public smarttac.pagescom.as_textfieldadvanced _txtcontact = null;
public smarttac.pagescom.as_textfieldadvanced _txtemail = null;
public anywheresoftware.b4a.objects.EditTextWrapper _txtpassword = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _imgpasswordtoggle = null;
public boolean _ispasswordvisible = false;
public anywheresoftware.b4a.objects.collections.Map _fieldmap = null;
public b4a.example.dateutils _dateutils = null;
public smarttac.pagescom.main _main = null;
public smarttac.pagescom.starter _starter = null;
public smarttac.pagescom.b4xpages _b4xpages = null;
public smarttac.pagescom.b4xcollections _b4xcollections = null;
public smarttac.pagescom.xuiviewsutils _xuiviewsutils = null;
public String  _b4xpage_appear() throws Exception{
int _i = 0;
 //BA.debugLineNum = 50;BA.debugLine="Private Sub B4XPage_Appear";
 //BA.debugLineNum = 51;BA.debugLine="Log(\"Create account form!\")";
__c.LogImpl("042795009","Create account form!",0);
 //BA.debugLineNum = 52;BA.debugLine="clv1.Clear ' Clear existing items";
_clv1._clear();
 //BA.debugLineNum = 53;BA.debugLine="For i = 0 To UserInfo.Length - 1";
{
final int step3 = 1;
final int limit3 = (int) (_userinfo.length-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 54;BA.debugLine="clv1.Add(CreateListItem(UserInfo(i), i), UserInf";
_clv1._add(_createlistitem(_userinfo[_i],_i),(Object)(_userinfo[_i]));
 }
};
 //BA.debugLineNum = 56;BA.debugLine="End Sub";
return "";
}
public String  _b4xpage_created(anywheresoftware.b4a.objects.B4XViewWrapper _root1) throws Exception{
 //BA.debugLineNum = 36;BA.debugLine="Private Sub B4XPage_Created (Root1 As B4XView)";
 //BA.debugLineNum = 37;BA.debugLine="Root = Root1";
_root = _root1;
 //BA.debugLineNum = 38;BA.debugLine="Root.LoadLayout(\"CreateAccount\")";
_root.LoadLayout("CreateAccount",ba);
 //BA.debugLineNum = 39;BA.debugLine="B4XPages.SetTitle(Me, \"Create account\")";
_b4xpages._settitle /*String*/ (ba,this,(Object)("Create account"));
 //BA.debugLineNum = 40;BA.debugLine="gd.Initialize";
_gd._initialize /*String*/ (ba);
 //BA.debugLineNum = 41;BA.debugLine="gd.SetGradient(pnl11, \"TOP_BOTTOM\", Array(0xFF003";
_gd._setgradient /*String*/ ((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(_pnl11.getObject())),"TOP_BOTTOM",anywheresoftware.b4a.keywords.Common.ArrayToList(new Object[]{(Object)(((int)0xff003ba5)),(Object)(((int)0xff37517e))}));
 //BA.debugLineNum = 44;BA.debugLine="UserInfo = Array As String(\"First Name\", \"Last Na";
_userinfo = new String[]{"First Name","Last Name","Birthday","Gender","Civil Status","Nationality","Contact No.","Email","Password","label","button"};
 //BA.debugLineNum = 47;BA.debugLine="fieldMap.Initialize";
_fieldmap.Initialize();
 //BA.debugLineNum = 48;BA.debugLine="End Sub";
return "";
}
public String  _btncreateaccount_click() throws Exception{
anywheresoftware.b4a.objects.collections.Map _formdata = null;
int _i = 0;
String _fieldname = "";
smarttac.pagescom.as_textfieldadvanced _txtfieldref = null;
String _key = "";
 //BA.debugLineNum = 228;BA.debugLine="Private Sub btnCreateAccount_Click";
 //BA.debugLineNum = 229;BA.debugLine="Log(\"Create Account button clicked!\")";
__c.LogImpl("044761089","Create Account button clicked!",0);
 //BA.debugLineNum = 232;BA.debugLine="Dim formData As Map";
_formdata = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 233;BA.debugLine="formData.Initialize";
_formdata.Initialize();
 //BA.debugLineNum = 239;BA.debugLine="For i = 0 To clv1.Size - 1";
{
final int step4 = 1;
final int limit4 = (int) (_clv1._getsize()-1);
_i = (int) (0) ;
for (;_i <= limit4 ;_i = _i + step4 ) {
 //BA.debugLineNum = 240;BA.debugLine="Dim fieldName As String = clv1.GetValue(i)";
_fieldname = BA.ObjectToString(_clv1._getvalue(_i));
 //BA.debugLineNum = 242;BA.debugLine="If fieldName = \"Gender\" Then";
if ((_fieldname).equals("Gender")) { 
 //BA.debugLineNum = 243;BA.debugLine="formData.Put(fieldName, spnGender.SelectedItem)";
_formdata.Put((Object)(_fieldname),(Object)(_spngender.getSelectedItem()));
 //BA.debugLineNum = 244;BA.debugLine="Log(fieldName & \": \" & spnGender.SelectedItem)";
__c.LogImpl("044761104",_fieldname+": "+_spngender.getSelectedItem(),0);
 }else if((_fieldname).equals("Civil Status")) { 
 //BA.debugLineNum = 246;BA.debugLine="formData.Put(fieldName, spnCivilStatus.Selected";
_formdata.Put((Object)(_fieldname),(Object)(_spncivilstatus.getSelectedItem()));
 //BA.debugLineNum = 247;BA.debugLine="Log(fieldName & \": \" & spnCivilStatus.SelectedI";
__c.LogImpl("044761107",_fieldname+": "+_spncivilstatus.getSelectedItem(),0);
 }else if((_fieldname).equals("Nationality")) { 
 //BA.debugLineNum = 249;BA.debugLine="formData.Put(fieldName, spnNationality.Selected";
_formdata.Put((Object)(_fieldname),(Object)(_spnnationality.getSelectedItem()));
 //BA.debugLineNum = 250;BA.debugLine="Log(fieldName & \": \" & spnNationality.SelectedI";
__c.LogImpl("044761110",_fieldname+": "+_spnnationality.getSelectedItem(),0);
 }else if((_fieldname).equals("Password")) { 
 //BA.debugLineNum = 252;BA.debugLine="formData.Put(fieldName, txtPassword.Text)";
_formdata.Put((Object)(_fieldname),(Object)(_txtpassword.getText()));
 //BA.debugLineNum = 253;BA.debugLine="Log(fieldName & \": \" & txtPassword.Text)";
__c.LogImpl("044761113",_fieldname+": "+_txtpassword.getText(),0);
 }else if((_fieldname).equals("label") == false && (_fieldname).equals("button") == false) { 
 //BA.debugLineNum = 256;BA.debugLine="Dim txtFieldRef As AS_TextFieldAdvanced = field";
_txtfieldref = (smarttac.pagescom.as_textfieldadvanced)(_fieldmap.Get((Object)(_fieldname)));
 //BA.debugLineNum = 257;BA.debugLine="formData.Put(fieldName, txtFieldRef.Text)";
_formdata.Put((Object)(_fieldname),(Object)(_txtfieldref._gettext /*String*/ ()));
 //BA.debugLineNum = 258;BA.debugLine="Log(fieldName & \": \" & txtFieldRef.Text)";
__c.LogImpl("044761118",_fieldname+": "+_txtfieldref._gettext /*String*/ (),0);
 };
 }
};
 //BA.debugLineNum = 262;BA.debugLine="Log(\"Form data collected: \" & formData.Size & \" f";
__c.LogImpl("044761122","Form data collected: "+BA.NumberToString(_formdata.getSize())+" fields",0);
 //BA.debugLineNum = 265;BA.debugLine="Log(\"=== CAPTURED FORM DATA ===\")";
__c.LogImpl("044761125","=== CAPTURED FORM DATA ===",0);
 //BA.debugLineNum = 266;BA.debugLine="For Each key As String In formData.Keys";
{
final anywheresoftware.b4a.BA.IterableList group26 = _formdata.Keys();
final int groupLen26 = group26.getSize()
;int index26 = 0;
;
for (; index26 < groupLen26;index26++){
_key = BA.ObjectToString(group26.Get(index26));
 //BA.debugLineNum = 267;BA.debugLine="Log(key & \": \" & formData.Get(key))";
__c.LogImpl("044761127",_key+": "+BA.ObjectToString(_formdata.Get((Object)(_key))),0);
 }
};
 //BA.debugLineNum = 269;BA.debugLine="Log(\"=== END FORM DATA ===\")";
__c.LogImpl("044761129","=== END FORM DATA ===",0);
 //BA.debugLineNum = 272;BA.debugLine="Log(\"Summary:\")";
__c.LogImpl("044761132","Summary:",0);
 //BA.debugLineNum = 273;BA.debugLine="Log(\"- Text Fields: \" & (formData.Size - 3) & \" (";
__c.LogImpl("044761133","- Text Fields: "+BA.NumberToString((_formdata.getSize()-3))+" (showing placeholder values)",0);
 //BA.debugLineNum = 274;BA.debugLine="Log(\"- Dropdown Fields: 3 (Gender, Civil Status,";
__c.LogImpl("044761134","- Dropdown Fields: 3 (Gender, Civil Status, Nationality)",0);
 //BA.debugLineNum = 275;BA.debugLine="Log(\"- Password Field: 1\")";
__c.LogImpl("044761135","- Password Field: 1",0);
 //BA.debugLineNum = 276;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Dim gd As GradientMaker";
_gd = new smarttac.pagescom.gradientmaker();
 //BA.debugLineNum = 3;BA.debugLine="Private Root As B4XView 'ignore";
_root = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 4;BA.debugLine="Private xui As XUI 'ignore";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 5;BA.debugLine="Private clv1 As CustomListView";
_clv1 = new b4a.example3.customlistview();
 //BA.debugLineNum = 6;BA.debugLine="Private lbl As Label";
_lbl = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 7;BA.debugLine="Private pnl11 As Panel";
_pnl11 = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 8;BA.debugLine="Dim UserInfo(10) As String";
_userinfo = new String[(int) (10)];
java.util.Arrays.fill(_userinfo,"");
 //BA.debugLineNum = 9;BA.debugLine="Private txtField As AS_TextFieldAdvanced";
_txtfield = new smarttac.pagescom.as_textfieldadvanced();
 //BA.debugLineNum = 12;BA.debugLine="Private spnGender As Spinner";
_spngender = new anywheresoftware.b4a.objects.SpinnerWrapper();
 //BA.debugLineNum = 13;BA.debugLine="Private spnCivilStatus As Spinner";
_spncivilstatus = new anywheresoftware.b4a.objects.SpinnerWrapper();
 //BA.debugLineNum = 14;BA.debugLine="Private spnNationality As Spinner";
_spnnationality = new anywheresoftware.b4a.objects.SpinnerWrapper();
 //BA.debugLineNum = 17;BA.debugLine="Private txtFirstName As AS_TextFieldAdvanced";
_txtfirstname = new smarttac.pagescom.as_textfieldadvanced();
 //BA.debugLineNum = 18;BA.debugLine="Private txtLastName As AS_TextFieldAdvanced";
_txtlastname = new smarttac.pagescom.as_textfieldadvanced();
 //BA.debugLineNum = 19;BA.debugLine="Private txtBirthday As AS_TextFieldAdvanced";
_txtbirthday = new smarttac.pagescom.as_textfieldadvanced();
 //BA.debugLineNum = 20;BA.debugLine="Private txtContact As AS_TextFieldAdvanced";
_txtcontact = new smarttac.pagescom.as_textfieldadvanced();
 //BA.debugLineNum = 21;BA.debugLine="Private txtEmail As AS_TextFieldAdvanced";
_txtemail = new smarttac.pagescom.as_textfieldadvanced();
 //BA.debugLineNum = 24;BA.debugLine="Private txtPassword As EditText";
_txtpassword = new anywheresoftware.b4a.objects.EditTextWrapper();
 //BA.debugLineNum = 25;BA.debugLine="Private imgPasswordToggle As ImageView";
_imgpasswordtoggle = new anywheresoftware.b4a.objects.ImageViewWrapper();
 //BA.debugLineNum = 26;BA.debugLine="Private isPasswordVisible As Boolean = False";
_ispasswordvisible = __c.False;
 //BA.debugLineNum = 29;BA.debugLine="Private fieldMap As Map";
_fieldmap = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 30;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.B4XViewWrapper  _createlistitem(String _text,int _index) throws Exception{
anywheresoftware.b4a.objects.B4XViewWrapper _p = null;
anywheresoftware.b4a.objects.LabelWrapper _lblterms = null;
anywheresoftware.b4a.objects.LabelWrapper _lblterms2 = null;
anywheresoftware.b4a.objects.ButtonWrapper _btncreateaccount = null;
anywheresoftware.b4a.objects.drawable.ColorDrawable _cdw = null;
 //BA.debugLineNum = 58;BA.debugLine="Private Sub CreateListItem(Text As String, Index A";
 //BA.debugLineNum = 59;BA.debugLine="Dim p As B4XView = xui.CreatePanel(\"\")";
_p = new anywheresoftware.b4a.objects.B4XViewWrapper();
_p = _xui.CreatePanel(ba,"");
 //BA.debugLineNum = 60;BA.debugLine="p.SetLayoutAnimated(0, 0, 0, clv1.AsView.Width, 7";
_p.SetLayoutAnimated((int) (0),(int) (0),(int) (0),_clv1._asview().getWidth(),__c.DipToCurrent((int) (70)));
 //BA.debugLineNum = 61;BA.debugLine="If Index < 9 Then";
if (_index<9) { 
 //BA.debugLineNum = 62;BA.debugLine="p.LoadLayout(\"FieldItem\") ' Load layout containi";
_p.LoadLayout("FieldItem",ba);
 //BA.debugLineNum = 65;BA.debugLine="txtField.Title.Text = Text ' Set the title to th";
_txtfield._gettitle /*smarttac.pagescom.as_textfieldadvanced._astextfieldadvanced_title*/ ().Text /*String*/  = _text;
 //BA.debugLineNum = 66;BA.debugLine="txtField.TextField.Text = \"\" ' Initialize with e";
_txtfield._gettextfield /*anywheresoftware.b4a.objects.B4XViewWrapper*/ ().setText(BA.ObjectToCharSequence(""));
 //BA.debugLineNum = 67;BA.debugLine="txtField.Tag = Text ' Set tag for data retrieval";
_txtfield._tag /*Object*/  = (Object)(_text);
 //BA.debugLineNum = 71;BA.debugLine="txtField.setRequiredField(True)";
_txtfield._setrequiredfield /*String*/ (__c.True);
 //BA.debugLineNum = 74;BA.debugLine="fieldMap.Put(Text, txtField)";
_fieldmap.Put((Object)(_text),(Object)(_txtfield));
 };
 //BA.debugLineNum = 79;BA.debugLine="If Text = \"Gender\" Then";
if ((_text).equals("Gender")) { 
 //BA.debugLineNum = 81;BA.debugLine="txtField.TextField.Visible = False";
_txtfield._gettextfield /*anywheresoftware.b4a.objects.B4XViewWrapper*/ ().setVisible(__c.False);
 //BA.debugLineNum = 82;BA.debugLine="spnGender.Initialize(\"spnGender_ItemClick\")";
_spngender.Initialize(ba,"spnGender_ItemClick");
 //BA.debugLineNum = 83;BA.debugLine="spnGender.TextColor = Colors.Black";
_spngender.setTextColor(__c.Colors.Black);
 //BA.debugLineNum = 84;BA.debugLine="spnGender.Tag = Text ' Set tag for data retrieva";
_spngender.setTag((Object)(_text));
 //BA.debugLineNum = 85;BA.debugLine="spnGender.Add(\"Male\")";
_spngender.Add("Male");
 //BA.debugLineNum = 86;BA.debugLine="spnGender.Add(\"Female\")";
_spngender.Add("Female");
 //BA.debugLineNum = 87;BA.debugLine="spnGender.SelectedIndex = 0";
_spngender.setSelectedIndex((int) (0));
 //BA.debugLineNum = 88;BA.debugLine="p.AddView(spnGender, 5%x, 30dip, p.Width - 10%x,";
_p.AddView((android.view.View)(_spngender.getObject()),__c.PerXToCurrent((float) (5),ba),__c.DipToCurrent((int) (30)),(int) (_p.getWidth()-__c.PerXToCurrent((float) (10),ba)),__c.DipToCurrent((int) (40)));
 //BA.debugLineNum = 89;BA.debugLine="Log(\"Gender Spinner created\")";
__c.LogImpl("042860575","Gender Spinner created",0);
 }else if((_text).equals("Civil Status")) { 
 //BA.debugLineNum = 92;BA.debugLine="txtField.TextField.Visible = False";
_txtfield._gettextfield /*anywheresoftware.b4a.objects.B4XViewWrapper*/ ().setVisible(__c.False);
 //BA.debugLineNum = 93;BA.debugLine="spnCivilStatus.Initialize(\"spnCivilStatus_ItemCl";
_spncivilstatus.Initialize(ba,"spnCivilStatus_ItemClick");
 //BA.debugLineNum = 94;BA.debugLine="spnCivilStatus.TextColor = Colors.Black";
_spncivilstatus.setTextColor(__c.Colors.Black);
 //BA.debugLineNum = 95;BA.debugLine="spnCivilStatus.Tag = Text ' Set tag for data ret";
_spncivilstatus.setTag((Object)(_text));
 //BA.debugLineNum = 96;BA.debugLine="spnCivilStatus.Add(\"Single\")";
_spncivilstatus.Add("Single");
 //BA.debugLineNum = 97;BA.debugLine="spnCivilStatus.Add(\"Married\")";
_spncivilstatus.Add("Married");
 //BA.debugLineNum = 98;BA.debugLine="spnCivilStatus.Add(\"Divorced\")";
_spncivilstatus.Add("Divorced");
 //BA.debugLineNum = 99;BA.debugLine="spnCivilStatus.Add(\"Widowed\")";
_spncivilstatus.Add("Widowed");
 //BA.debugLineNum = 100;BA.debugLine="spnCivilStatus.SelectedIndex = 0";
_spncivilstatus.setSelectedIndex((int) (0));
 //BA.debugLineNum = 101;BA.debugLine="p.AddView(spnCivilStatus, 5%x, 30dip, p.Width -";
_p.AddView((android.view.View)(_spncivilstatus.getObject()),__c.PerXToCurrent((float) (5),ba),__c.DipToCurrent((int) (30)),(int) (_p.getWidth()-__c.PerXToCurrent((float) (10),ba)),__c.DipToCurrent((int) (40)));
 //BA.debugLineNum = 102;BA.debugLine="Log(\"Civil Status Spinner created\")";
__c.LogImpl("042860588","Civil Status Spinner created",0);
 }else if((_text).equals("Nationality")) { 
 //BA.debugLineNum = 105;BA.debugLine="txtField.TextField.Visible = False";
_txtfield._gettextfield /*anywheresoftware.b4a.objects.B4XViewWrapper*/ ().setVisible(__c.False);
 //BA.debugLineNum = 106;BA.debugLine="spnNationality.Initialize(\"spnNationality_ItemCl";
_spnnationality.Initialize(ba,"spnNationality_ItemClick");
 //BA.debugLineNum = 107;BA.debugLine="spnNationality.TextColor = Colors.Black";
_spnnationality.setTextColor(__c.Colors.Black);
 //BA.debugLineNum = 108;BA.debugLine="spnNationality.Tag = Text ' Set tag for data ret";
_spnnationality.setTag((Object)(_text));
 //BA.debugLineNum = 109;BA.debugLine="spnNationality.Add(\"Filipino\")";
_spnnationality.Add("Filipino");
 //BA.debugLineNum = 110;BA.debugLine="spnNationality.Add(\"Foreign\")";
_spnnationality.Add("Foreign");
 //BA.debugLineNum = 111;BA.debugLine="spnNationality.SelectedIndex = 0";
_spnnationality.setSelectedIndex((int) (0));
 //BA.debugLineNum = 112;BA.debugLine="p.AddView(spnNationality, 5%x, 30dip, p.Width -";
_p.AddView((android.view.View)(_spnnationality.getObject()),__c.PerXToCurrent((float) (5),ba),__c.DipToCurrent((int) (30)),(int) (_p.getWidth()-__c.PerXToCurrent((float) (10),ba)),__c.DipToCurrent((int) (40)));
 //BA.debugLineNum = 113;BA.debugLine="Log(\"Nationality Spinner created\")";
__c.LogImpl("042860599","Nationality Spinner created",0);
 }else if((_text).equals("Password")) { 
 //BA.debugLineNum = 116;BA.debugLine="txtField.TextField.Visible = False";
_txtfield._gettextfield /*anywheresoftware.b4a.objects.B4XViewWrapper*/ ().setVisible(__c.False);
 //BA.debugLineNum = 126;BA.debugLine="txtPassword.Initialize(\"txtPassword\")";
_txtpassword.Initialize(ba,"txtPassword");
 //BA.debugLineNum = 127;BA.debugLine="txtPassword.InputType = 0x00000091 'TYPE_TEXT_VA";
_txtpassword.setInputType(((int)0x00000091));
 //BA.debugLineNum = 128;BA.debugLine="txtPassword.TextColor = Colors.Black";
_txtpassword.setTextColor(__c.Colors.Black);
 //BA.debugLineNum = 129;BA.debugLine="txtPassword.Tag = Text ' Set tag for data retrie";
_txtpassword.setTag((Object)(_text));
 //BA.debugLineNum = 131;BA.debugLine="txtPassword.Color = Colors.White";
_txtpassword.setColor(__c.Colors.White);
 //BA.debugLineNum = 132;BA.debugLine="txtPassword.PasswordMode = True";
_txtpassword.setPasswordMode(__c.True);
 //BA.debugLineNum = 133;BA.debugLine="p.AddView(txtPassword, 5%x, 30dip, p.Width - 50d";
_p.AddView((android.view.View)(_txtpassword.getObject()),__c.PerXToCurrent((float) (5),ba),__c.DipToCurrent((int) (30)),(int) (_p.getWidth()-__c.DipToCurrent((int) (50))),__c.DipToCurrent((int) (38)));
 //BA.debugLineNum = 136;BA.debugLine="imgPasswordToggle.Initialize(\"imgPasswordToggle\"";
_imgpasswordtoggle.Initialize(ba,"imgPasswordToggle");
 //BA.debugLineNum = 137;BA.debugLine="imgPasswordToggle.Tag = txtPassword";
_imgpasswordtoggle.setTag((Object)(_txtpassword.getObject()));
 //BA.debugLineNum = 138;BA.debugLine="imgPasswordToggle.SetBackgroundImage(LoadBitmap(";
_imgpasswordtoggle.SetBackgroundImageNew((android.graphics.Bitmap)(__c.LoadBitmap(__c.File.getDirAssets(),"visible.png").getObject()));
 //BA.debugLineNum = 139;BA.debugLine="p.AddView(imgPasswordToggle, p.Width - 45dip, 35";
_p.AddView((android.view.View)(_imgpasswordtoggle.getObject()),(int) (_p.getWidth()-__c.DipToCurrent((int) (45))),__c.DipToCurrent((int) (35)),__c.DipToCurrent((int) (33)),__c.DipToCurrent((int) (33)));
 //BA.debugLineNum = 142;BA.debugLine="Log(\"Custom password field created with same des";
__c.LogImpl("042860628","Custom password field created with same design",0);
 }else if((_text).equals("label")) { 
 //BA.debugLineNum = 146;BA.debugLine="Dim lblTerms As Label";
_lblterms = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 147;BA.debugLine="lblTerms.Initialize(\"\")";
_lblterms.Initialize(ba,"");
 //BA.debugLineNum = 148;BA.debugLine="lblTerms.Text = \"By creating an account, you agr";
_lblterms.setText(BA.ObjectToCharSequence("By creating an account, you agree to the "));
 //BA.debugLineNum = 149;BA.debugLine="lblTerms.TextSize = 12";
_lblterms.setTextSize((float) (12));
 //BA.debugLineNum = 150;BA.debugLine="lblTerms.TextColor = Colors.White";
_lblterms.setTextColor(__c.Colors.White);
 //BA.debugLineNum = 151;BA.debugLine="lblTerms.Gravity = Gravity.CENTER";
_lblterms.setGravity(__c.Gravity.CENTER);
 //BA.debugLineNum = 152;BA.debugLine="p.AddView(lblTerms, 5%x, -5dip, p.Width - 10%x,";
_p.AddView((android.view.View)(_lblterms.getObject()),__c.PerXToCurrent((float) (5),ba),(int) (-__c.DipToCurrent((int) (5))),(int) (_p.getWidth()-__c.PerXToCurrent((float) (10),ba)),__c.DipToCurrent((int) (50)));
 //BA.debugLineNum = 153;BA.debugLine="Dim lblTerms2 As Label";
_lblterms2 = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 154;BA.debugLine="lblTerms2.Initialize(\"\")";
_lblterms2.Initialize(ba,"");
 //BA.debugLineNum = 155;BA.debugLine="lblTerms2.Text = \"Terms & Conditions And Private";
_lblterms2.setText(BA.ObjectToCharSequence("Terms & Conditions And Private Policy"));
 //BA.debugLineNum = 156;BA.debugLine="lblTerms2.TextSize = 14";
_lblterms2.setTextSize((float) (14));
 //BA.debugLineNum = 157;BA.debugLine="lblTerms2.TextColor = Colors.White";
_lblterms2.setTextColor(__c.Colors.White);
 //BA.debugLineNum = 158;BA.debugLine="lblTerms2.Gravity = Gravity.CENTER";
_lblterms2.setGravity(__c.Gravity.CENTER);
 //BA.debugLineNum = 159;BA.debugLine="p.AddView(lblTerms2, 5%x, 9dip, p.Width - 10%x,";
_p.AddView((android.view.View)(_lblterms2.getObject()),__c.PerXToCurrent((float) (5),ba),__c.DipToCurrent((int) (9)),(int) (_p.getWidth()-__c.PerXToCurrent((float) (10),ba)),__c.DipToCurrent((int) (50)));
 //BA.debugLineNum = 160;BA.debugLine="Log(\"Terms and conditions label created\")";
__c.LogImpl("042860646","Terms and conditions label created",0);
 }else if((_text).equals("button")) { 
 //BA.debugLineNum = 163;BA.debugLine="Dim btnCreateAccount As Button";
_btncreateaccount = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 164;BA.debugLine="btnCreateAccount.Initialize(\"btnCreateAccount\")";
_btncreateaccount.Initialize(ba,"btnCreateAccount");
 //BA.debugLineNum = 165;BA.debugLine="btnCreateAccount.Text = \"Create Account\"";
_btncreateaccount.setText(BA.ObjectToCharSequence("Create Account"));
 //BA.debugLineNum = 166;BA.debugLine="btnCreateAccount.TextSize = 16";
_btncreateaccount.setTextSize((float) (16));
 //BA.debugLineNum = 167;BA.debugLine="btnCreateAccount.TextColor = Colors.RGB(55,81,12";
_btncreateaccount.setTextColor(__c.Colors.RGB((int) (55),(int) (81),(int) (126)));
 //BA.debugLineNum = 170;BA.debugLine="Private cdw As ColorDrawable";
_cdw = new anywheresoftware.b4a.objects.drawable.ColorDrawable();
 //BA.debugLineNum = 171;BA.debugLine="cdw.Initialize(Colors.RGB(244,244,244), 10dip)";
_cdw.Initialize(__c.Colors.RGB((int) (244),(int) (244),(int) (244)),__c.DipToCurrent((int) (10)));
 //BA.debugLineNum = 172;BA.debugLine="btnCreateAccount.Background = cdw";
_btncreateaccount.setBackground((android.graphics.drawable.Drawable)(_cdw.getObject()));
 //BA.debugLineNum = 174;BA.debugLine="p.AddView(btnCreateAccount, 5%x, 5dip, p.Width -";
_p.AddView((android.view.View)(_btncreateaccount.getObject()),__c.PerXToCurrent((float) (5),ba),__c.DipToCurrent((int) (5)),(int) (_p.getWidth()-__c.PerXToCurrent((float) (10),ba)),__c.DipToCurrent((int) (45)));
 //BA.debugLineNum = 175;BA.debugLine="Log(\"Create Account button with gradient and bor";
__c.LogImpl("042860661","Create Account button with gradient and border created",0);
 };
 //BA.debugLineNum = 179;BA.debugLine="If Index < 9 Then";
if (_index<9) { 
 //BA.debugLineNum = 180;BA.debugLine="txtField.Refresh";
_txtfield._refresh /*String*/ ();
 };
 //BA.debugLineNum = 183;BA.debugLine="Log(\"Added item: \" & Text & \" at index: \" & Index";
__c.LogImpl("042860669","Added item: "+_text+" at index: "+BA.NumberToString(_index),0);
 //BA.debugLineNum = 184;BA.debugLine="Return p ' Return the panel";
if (true) return _p;
 //BA.debugLineNum = 185;BA.debugLine="End Sub";
return null;
}
public String  _imgpasswordtoggle_click() throws Exception{
int _textlength = 0;
 //BA.debugLineNum = 202;BA.debugLine="Private Sub imgPasswordToggle_Click";
 //BA.debugLineNum = 204;BA.debugLine="Dim textLength As Int = txtPassword.Text.Length";
_textlength = _txtpassword.getText().length();
 //BA.debugLineNum = 205;BA.debugLine="Log(textLength)";
__c.LogImpl("044564483",BA.NumberToString(_textlength),0);
 //BA.debugLineNum = 206;BA.debugLine="If isPasswordVisible Then";
if (_ispasswordvisible) { 
 //BA.debugLineNum = 208;BA.debugLine="txtPassword.InputType = 0x00000091 'TYPE_TEXT_VA";
_txtpassword.setInputType(((int)0x00000091));
 //BA.debugLineNum = 209;BA.debugLine="isPasswordVisible = False";
_ispasswordvisible = __c.False;
 //BA.debugLineNum = 210;BA.debugLine="txtPassword.PasswordMode = True";
_txtpassword.setPasswordMode(__c.True);
 //BA.debugLineNum = 211;BA.debugLine="Log(\"Password hidden\")";
__c.LogImpl("044564489","Password hidden",0);
 //BA.debugLineNum = 214;BA.debugLine="txtPassword.SelectionStart = textLength";
_txtpassword.setSelectionStart(_textlength);
 }else {
 //BA.debugLineNum = 217;BA.debugLine="txtPassword.InputType = 0x00000001 'TYPE_TEXT";
_txtpassword.setInputType(((int)0x00000001));
 //BA.debugLineNum = 218;BA.debugLine="isPasswordVisible = True";
_ispasswordvisible = __c.True;
 //BA.debugLineNum = 219;BA.debugLine="txtPassword.PasswordMode = False";
_txtpassword.setPasswordMode(__c.False);
 //BA.debugLineNum = 220;BA.debugLine="Log(\"Password shown\")";
__c.LogImpl("044564498","Password shown",0);
 //BA.debugLineNum = 221;BA.debugLine="txtPassword.SelectionStart = textLength";
_txtpassword.setSelectionStart(_textlength);
 };
 //BA.debugLineNum = 225;BA.debugLine="txtPassword.RequestFocus";
_txtpassword.RequestFocus();
 //BA.debugLineNum = 226;BA.debugLine="End Sub";
return "";
}
public Object  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 32;BA.debugLine="Public Sub Initialize As Object";
 //BA.debugLineNum = 33;BA.debugLine="Return Me";
if (true) return this;
 //BA.debugLineNum = 34;BA.debugLine="End Sub";
return null;
}
public String  _spncivilstatus_itemclick(int _index,Object _value) throws Exception{
 //BA.debugLineNum = 192;BA.debugLine="Sub spnCivilStatus_ItemClick (Index As Int, Value";
 //BA.debugLineNum = 193;BA.debugLine="Log(\"*** CIVIL STATUS SPINNER EVENT TRIGGERED ***";
__c.LogImpl("044171265","*** CIVIL STATUS SPINNER EVENT TRIGGERED ***",0);
 //BA.debugLineNum = 194;BA.debugLine="Log(\"Civil Status Spinner - Selected index: \" & I";
__c.LogImpl("044171266","Civil Status Spinner - Selected index: "+BA.NumberToString(_index)+", Value: "+BA.ObjectToString(_value),0);
 //BA.debugLineNum = 195;BA.debugLine="End Sub";
return "";
}
public String  _spngender_itemclick(int _index,Object _value) throws Exception{
 //BA.debugLineNum = 187;BA.debugLine="Sub spnGender_ItemClick (Index As Int, Value As Ob";
 //BA.debugLineNum = 188;BA.debugLine="Log(\"*** GENDER SPINNER EVENT TRIGGERED ***\")";
__c.LogImpl("043778049","*** GENDER SPINNER EVENT TRIGGERED ***",0);
 //BA.debugLineNum = 189;BA.debugLine="Log(\"Gender Spinner - Selected index: \" & Index &";
__c.LogImpl("043778050","Gender Spinner - Selected index: "+BA.NumberToString(_index)+", Value: "+BA.ObjectToString(_value),0);
 //BA.debugLineNum = 190;BA.debugLine="End Sub";
return "";
}
public String  _spnnationality_itemclick(int _index,Object _value) throws Exception{
 //BA.debugLineNum = 197;BA.debugLine="Sub spnNationality_ItemClick (Index As Int, Value";
 //BA.debugLineNum = 198;BA.debugLine="Log(\"*** NATIONALITY SPINNER EVENT TRIGGERED ***\"";
__c.LogImpl("044105729","*** NATIONALITY SPINNER EVENT TRIGGERED ***",0);
 //BA.debugLineNum = 199;BA.debugLine="Log(\"Nationality Spinner - Selected index: \" & In";
__c.LogImpl("044105730","Nationality Spinner - Selected index: "+BA.NumberToString(_index)+", Value: "+BA.ObjectToString(_value),0);
 //BA.debugLineNum = 200;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
if (BA.fastSubCompare(sub, "B4XPAGE_CREATED"))
	return _b4xpage_created((anywheresoftware.b4a.objects.B4XViewWrapper) args[0]);
return BA.SubDelegator.SubNotFound;
}
}
