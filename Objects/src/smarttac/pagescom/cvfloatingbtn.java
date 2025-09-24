package smarttac.pagescom;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class cvfloatingbtn extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "smarttac.pagescom.cvfloatingbtn");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", smarttac.pagescom.cvfloatingbtn.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public String _meventname = "";
public Object _mcallback = null;
public anywheresoftware.b4a.objects.PanelWrapper _mbase = null;
public int _defaultcolorconstant = 0;
public int _action_down = 0;
public int _action_up = 0;
public float _downx = 0f;
public float _downy = 0f;
public long _s1 = 0L;
public long _s2 = 0L;
public long _diff = 0L;
public b4a.example.dateutils _dateutils = null;
public smarttac.pagescom.main _main = null;
public smarttac.pagescom.starter _starter = null;
public smarttac.pagescom.b4xpages _b4xpages = null;
public smarttac.pagescom.b4xcollections _b4xcollections = null;
public smarttac.pagescom.xuiviewsutils _xuiviewsutils = null;
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 12;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 13;BA.debugLine="Private mEventName As String 'ignore";
_meventname = "";
 //BA.debugLineNum = 14;BA.debugLine="Private mCallBack As Object 'ignore";
_mcallback = new Object();
 //BA.debugLineNum = 15;BA.debugLine="Private mBase As Panel";
_mbase = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 16;BA.debugLine="Private Const DefaultColorConstant As Int = -9848";
_defaultcolorconstant = (int) (-984833);
 //BA.debugLineNum = 17;BA.debugLine="Private Const ACTION_DOWN=0,ACTION_UP=1 As Int";
_action_down = (int) (0);
_action_up = (int) (1);
 //BA.debugLineNum = 18;BA.debugLine="Private downx, downy  As Float";
_downx = 0f;
_downy = 0f;
 //BA.debugLineNum = 19;BA.debugLine="Private S1,S2,Diff As Long";
_s1 = 0L;
_s2 = 0L;
_diff = 0L;
 //BA.debugLineNum = 20;BA.debugLine="End Sub";
return "";
}
public String  _designercreateview(anywheresoftware.b4a.objects.PanelWrapper _base,anywheresoftware.b4a.objects.LabelWrapper _lbl,anywheresoftware.b4a.objects.collections.Map _props) throws Exception{
String _imgfl = "";
 //BA.debugLineNum = 27;BA.debugLine="Public Sub DesignerCreateView (Base As Panel, Lbl";
 //BA.debugLineNum = 28;BA.debugLine="mBase = Base";
_mbase = _base;
 //BA.debugLineNum = 29;BA.debugLine="Private ImgFl As String";
_imgfl = "";
 //BA.debugLineNum = 30;BA.debugLine="ImgFl = Props.Get(\"ImageFile\")";
_imgfl = BA.ObjectToString(_props.Get((Object)("ImageFile")));
 //BA.debugLineNum = 35;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.PanelWrapper  _getbase() throws Exception{
 //BA.debugLineNum = 37;BA.debugLine="Public Sub GetBase As Panel";
 //BA.debugLineNum = 38;BA.debugLine="Return mBase";
if (true) return _mbase;
 //BA.debugLineNum = 39;BA.debugLine="End Sub";
return null;
}
public String  _initialize(anywheresoftware.b4a.BA _ba,Object _callback,String _eventname) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 22;BA.debugLine="Public Sub Initialize (Callback As Object, EventNa";
 //BA.debugLineNum = 23;BA.debugLine="mEventName = EventName";
_meventname = _eventname;
 //BA.debugLineNum = 24;BA.debugLine="mCallBack = Callback";
_mcallback = _callback;
 //BA.debugLineNum = 25;BA.debugLine="End Sub";
return "";
}
public boolean  _panel_touch(Object _viewtag,int _action,float _x,float _y,Object _motionevent) throws Exception{
 //BA.debugLineNum = 59;BA.debugLine="Private Sub Panel_Touch(ViewTag As Object, Action";
 //BA.debugLineNum = 60;BA.debugLine="If Action = ACTION_DOWN Then";
if (_action==_action_down) { 
 //BA.debugLineNum = 61;BA.debugLine="downx = x";
_downx = _x;
 //BA.debugLineNum = 62;BA.debugLine="downy = y";
_downy = _y;
 //BA.debugLineNum = 63;BA.debugLine="S1 = DateTime.Now";
_s1 = __c.DateTime.getNow();
 }else if(_action==_action_up) { 
 //BA.debugLineNum = 65;BA.debugLine="S2 = DateTime.Now";
_s2 = __c.DateTime.getNow();
 //BA.debugLineNum = 66;BA.debugLine="Diff = S2 - S1";
_diff = (long) (_s2-_s1);
 //BA.debugLineNum = 68;BA.debugLine="If Diff <= 199 Then";
if (_diff<=199) { 
 //BA.debugLineNum = 69;BA.debugLine="If SubExists(mCallBack,mEventName.Trim & \"_Clic";
if (__c.SubExists(ba,_mcallback,_meventname.trim()+"_Clicked")) { 
__c.CallSubNew3(ba,_mcallback,_meventname.trim()+"_Clicked",(Object)(_x),(Object)(_y));};
 };
 }else {
 //BA.debugLineNum = 72;BA.debugLine="mBase.Left = mBase.Left + x - downx";
_mbase.setLeft((int) (_mbase.getLeft()+_x-_downx));
 //BA.debugLineNum = 73;BA.debugLine="mBase.Top = mBase.Top + y - downy";
_mbase.setTop((int) (_mbase.getTop()+_y-_downy));
 //BA.debugLineNum = 74;BA.debugLine="mBase.Left = mBase.Left";
_mbase.setLeft(_mbase.getLeft());
 //BA.debugLineNum = 75;BA.debugLine="mBase.Top = mBase.Top";
_mbase.setTop(_mbase.getTop());
 };
 //BA.debugLineNum = 77;BA.debugLine="Return True";
if (true) return __c.True;
 //BA.debugLineNum = 78;BA.debugLine="End Sub";
return false;
}
public String  _setleft(int _left) throws Exception{
 //BA.debugLineNum = 41;BA.debugLine="Public Sub setLeft(Left As Int)";
 //BA.debugLineNum = 42;BA.debugLine="mBase.Left  = Left";
_mbase.setLeft(_left);
 //BA.debugLineNum = 43;BA.debugLine="End Sub";
return "";
}
public String  _setontouchlistener(anywheresoftware.b4a.objects.ConcreteViewWrapper _myview) throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _ref = null;
 //BA.debugLineNum = 53;BA.debugLine="Private Sub SetOnTouchListener(MyView As View)";
 //BA.debugLineNum = 54;BA.debugLine="Dim ref As Reflector";
_ref = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 55;BA.debugLine="ref.Target = MyView";
_ref.Target = (Object)(_myview.getObject());
 //BA.debugLineNum = 56;BA.debugLine="ref.SetOnTouchListener(\"Panel_Touch\")";
_ref.SetOnTouchListener(ba,"Panel_Touch");
 //BA.debugLineNum = 57;BA.debugLine="End Sub";
return "";
}
public String  _settop(int _top) throws Exception{
 //BA.debugLineNum = 45;BA.debugLine="Public Sub setTop(Top As Int)";
 //BA.debugLineNum = 46;BA.debugLine="mBase.Top = Top";
_mbase.setTop(_top);
 //BA.debugLineNum = 47;BA.debugLine="End Sub";
return "";
}
public String  _setvisible(boolean _flag) throws Exception{
 //BA.debugLineNum = 49;BA.debugLine="Public Sub setVisible(Flag As Boolean)";
 //BA.debugLineNum = 50;BA.debugLine="mBase.Visible = Flag";
_mbase.setVisible(_flag);
 //BA.debugLineNum = 51;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
