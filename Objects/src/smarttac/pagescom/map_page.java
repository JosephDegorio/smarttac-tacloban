package smarttac.pagescom;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class map_page extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "smarttac.pagescom.map_page");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", smarttac.pagescom.map_page.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.B4XViewWrapper _root = null;
public anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.MapFragmentWrapper _mapfragment1 = null;
public anywheresoftware.b4a.objects.ButtonWrapper _btnback = null;
public anywheresoftware.b4a.objects.RuntimePermissions _rp = null;
public anywheresoftware.b4a.objects.MapFragmentWrapper.GoogleMapWrapper _gmap = null;
public anywheresoftware.b4a.objects.collections.List _coordlatlist = null;
public anywheresoftware.b4a.objects.collections.List _coordlonlist = null;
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
public ResumableSub_B4XPage_CloseRequest(smarttac.pagescom.map_page parent) {
this.parent = parent;
}
smarttac.pagescom.map_page parent;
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
 //BA.debugLineNum = 70;BA.debugLine="Dim pm0 As String";
_pm0 = "";
 //BA.debugLineNum = 71;BA.debugLine="DateTime.DateFormat = \"yyyy\"";
parent.__c.DateTime.setDateFormat("yyyy");
 //BA.debugLineNum = 72;BA.debugLine="pm0 = DateTime.Date(DateTime.Now)";
_pm0 = parent.__c.DateTime.Date(parent.__c.DateTime.getNow());
 //BA.debugLineNum = 73;BA.debugLine="Msgbox2Async(\"Exit application?\", \"Smart Tacloban";
parent.__c.Msgbox2Async(BA.ObjectToCharSequence("Exit application?"),BA.ObjectToCharSequence("Smart Tacloban "+_pm0),"Yes","Cancel","Main page",parent.__c.LoadBitmap(parent.__c.File.getDirAssets(),"icon.png"),ba,parent.__c.False);
 //BA.debugLineNum = 74;BA.debugLine="Wait For Msgbox_Result (Result As Int)";
parent.__c.WaitFor("msgbox_result", ba, this, null);
this.state = 7;
return;
case 7:
//C
this.state = 1;
_result = (Integer) result[0];
;
 //BA.debugLineNum = 75;BA.debugLine="If Result = DialogResponse.POSITIVE Then";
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
 //BA.debugLineNum = 76;BA.debugLine="ExitApplication";
parent.__c.ExitApplication();
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 81;BA.debugLine="B4XPages.ShowPage(\"MainPage\")";
parent._b4xpages._showpage /*String*/ (ba,"MainPage");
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
public void  _b4xpage_created(anywheresoftware.b4a.objects.B4XViewWrapper _root1) throws Exception{
ResumableSub_B4XPage_Created rsub = new ResumableSub_B4XPage_Created(this,_root1);
rsub.resume(ba, null);
}
public static class ResumableSub_B4XPage_Created extends BA.ResumableSub {
public ResumableSub_B4XPage_Created(smarttac.pagescom.map_page parent,anywheresoftware.b4a.objects.B4XViewWrapper _root1) {
this.parent = parent;
this._root1 = _root1;
}
smarttac.pagescom.map_page parent;
anywheresoftware.b4a.objects.B4XViewWrapper _root1;
String _permission = "";
boolean _result = false;
anywheresoftware.b4a.objects.MapFragmentWrapper.LatLngWrapper _latlon = null;
anywheresoftware.b4a.objects.MapFragmentWrapper.CameraPositionWrapper _cp = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 18;BA.debugLine="coordLatList.Initialize";
parent._coordlatlist.Initialize();
 //BA.debugLineNum = 19;BA.debugLine="coordLonList.Initialize";
parent._coordlonlist.Initialize();
 //BA.debugLineNum = 20;BA.debugLine="Root = Root1";
parent._root = _root1;
 //BA.debugLineNum = 21;BA.debugLine="Root.LoadLayout(\"map_Layout\")";
parent._root.LoadLayout("map_Layout",ba);
 //BA.debugLineNum = 22;BA.debugLine="Wait For MapFragment1_Ready";
parent.__c.WaitFor("mapfragment1_ready", ba, this, null);
this.state = 11;
return;
case 11:
//C
this.state = 1;
;
 //BA.debugLineNum = 23;BA.debugLine="gmap = MapFragment1.GetMap";
parent._gmap = parent._mapfragment1.GetMap();
 //BA.debugLineNum = 24;BA.debugLine="loadCoordinates";
parent._loadcoordinates();
 //BA.debugLineNum = 25;BA.debugLine="If gmap.IsInitialized Then";
if (true) break;

case 1:
//if
this.state = 10;
if (parent._gmap.IsInitialized()) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 28;BA.debugLine="rp.CheckAndRequest(rp.PERMISSION_ACCESS_FINE_LOC";
parent._rp.CheckAndRequest(ba,parent._rp.PERMISSION_ACCESS_FINE_LOCATION);
 //BA.debugLineNum = 29;BA.debugLine="Wait For B4XPage_PermissionResult (Permission As";
parent.__c.WaitFor("b4xpage_permissionresult", ba, this, null);
this.state = 12;
return;
case 12:
//C
this.state = 4;
_permission = (String) result[0];
_result = (Boolean) result[1];
;
 //BA.debugLineNum = 30;BA.debugLine="If Result Then";
if (true) break;

case 4:
//if
this.state = 9;
if (_result) { 
this.state = 6;
}else {
this.state = 8;
}if (true) break;

case 6:
//C
this.state = 9;
 //BA.debugLineNum = 32;BA.debugLine="Dim latlon As LatLng";
_latlon = new anywheresoftware.b4a.objects.MapFragmentWrapper.LatLngWrapper();
 //BA.debugLineNum = 33;BA.debugLine="latlon.Initialize(11.241281,125.0065651)";
_latlon.Initialize(11.241281,125.0065651);
 //BA.debugLineNum = 34;BA.debugLine="Log(\"GMAP initailized\")";
parent.__c.LogImpl("01769489","GMAP initailized",0);
 //BA.debugLineNum = 35;BA.debugLine="Dim cp As CameraPosition";
_cp = new anywheresoftware.b4a.objects.MapFragmentWrapper.CameraPositionWrapper();
 //BA.debugLineNum = 36;BA.debugLine="cp.Initialize(11.241281,125.0065651, 14)";
_cp.Initialize(11.241281,125.0065651,(float) (14));
 //BA.debugLineNum = 37;BA.debugLine="gmap.AnimateCamera(cp)";
parent._gmap.AnimateCamera((com.google.android.gms.maps.model.CameraPosition)(_cp.getObject()));
 //BA.debugLineNum = 38;BA.debugLine="Sleep(500)";
parent.__c.Sleep(ba,this,(int) (500));
this.state = 13;
return;
case 13:
//C
this.state = 9;
;
 //BA.debugLineNum = 40;BA.debugLine="showAll_ECenter";
parent._showall_ecenter();
 if (true) break;

case 8:
//C
this.state = 9;
 //BA.debugLineNum = 42;BA.debugLine="Log(\"No permission!\")";
parent.__c.LogImpl("01769497","No permission!",0);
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
 //BA.debugLineNum = 48;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public void  _mapfragment1_ready() throws Exception{
}
public void  _b4xpage_permissionresult(String _permission,boolean _result) throws Exception{
}
public String  _btnback_click() throws Exception{
 //BA.debugLineNum = 51;BA.debugLine="Private Sub btnback_Click";
 //BA.debugLineNum = 52;BA.debugLine="B4XPages.ShowPage(\"MainPage\")";
_b4xpages._showpage /*String*/ (ba,"MainPage");
 //BA.debugLineNum = 53;BA.debugLine="End Sub";
return "";
}
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Private Root As B4XView 'ignore";
_root = new anywheresoftware.b4a.objects.B4XViewWrapper();
 //BA.debugLineNum = 3;BA.debugLine="Private xui As XUI 'ignore";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 4;BA.debugLine="Private MapFragment1 As MapFragment";
_mapfragment1 = new anywheresoftware.b4a.objects.MapFragmentWrapper();
 //BA.debugLineNum = 5;BA.debugLine="Private btnback As Button";
_btnback = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 6;BA.debugLine="Private rp As RuntimePermissions";
_rp = new anywheresoftware.b4a.objects.RuntimePermissions();
 //BA.debugLineNum = 7;BA.debugLine="Public gmap As GoogleMap";
_gmap = new anywheresoftware.b4a.objects.MapFragmentWrapper.GoogleMapWrapper();
 //BA.debugLineNum = 8;BA.debugLine="Private coordLatList,coordLonList As List";
_coordlatlist = new anywheresoftware.b4a.objects.collections.List();
_coordlonlist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 9;BA.debugLine="End Sub";
return "";
}
public Object  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 12;BA.debugLine="Public Sub Initialize As Object";
 //BA.debugLineNum = 13;BA.debugLine="Return Me";
if (true) return this;
 //BA.debugLineNum = 14;BA.debugLine="End Sub";
return null;
}
public String  _loadcoordinates() throws Exception{
 //BA.debugLineNum = 55;BA.debugLine="Sub loadCoordinates";
 //BA.debugLineNum = 56;BA.debugLine="coordLatList.Add(11.25074100782941)";
_coordlatlist.Add((Object)(11.25074100782941));
 //BA.debugLineNum = 57;BA.debugLine="coordLatList.Add(11.24173100782941)";
_coordlatlist.Add((Object)(11.24173100782941));
 //BA.debugLineNum = 58;BA.debugLine="coordLatList.Add(11.24623600782941)";
_coordlatlist.Add((Object)(11.24623600782941));
 //BA.debugLineNum = 59;BA.debugLine="coordLatList.Add(11.24623600782941)";
_coordlatlist.Add((Object)(11.24623600782941));
 //BA.debugLineNum = 61;BA.debugLine="coordLonList.Add(125.0047931047774)";
_coordlonlist.Add((Object)(125.0047931047774));
 //BA.debugLineNum = 62;BA.debugLine="coordLonList.Add(125.0047931047774)";
_coordlonlist.Add((Object)(125.0047931047774));
 //BA.debugLineNum = 63;BA.debugLine="coordLonList.Add(125.0099161047774)";
_coordlonlist.Add((Object)(125.0099161047774));
 //BA.debugLineNum = 64;BA.debugLine="coordLonList.Add(124.9996701047774)";
_coordlonlist.Add((Object)(124.9996701047774));
 //BA.debugLineNum = 65;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper  _setbitmapdensity(anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _b) throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
int _den = 0;
 //BA.debugLineNum = 97;BA.debugLine="Sub SetBitmapDensity(b As Bitmap) As Bitmap";
 //BA.debugLineNum = 98;BA.debugLine="Dim jo As JavaObject = b";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_b.getObject()));
 //BA.debugLineNum = 99;BA.debugLine="Dim den As Int = Density * 50";
_den = (int) (__c.Density*50);
 //BA.debugLineNum = 100;BA.debugLine="jo.RunMethod(\"setDensity\", Array(den))";
_jo.RunMethod("setDensity",new Object[]{(Object)(_den)});
 //BA.debugLineNum = 101;BA.debugLine="Return b";
if (true) return _b;
 //BA.debugLineNum = 102;BA.debugLine="End Sub";
return null;
}
public void  _showall_ecenter() throws Exception{
ResumableSub_showAll_ECenter rsub = new ResumableSub_showAll_ECenter(this);
rsub.resume(ba, null);
}
public static class ResumableSub_showAll_ECenter extends BA.ResumableSub {
public ResumableSub_showAll_ECenter(smarttac.pagescom.map_page parent) {
this.parent = parent;
}
smarttac.pagescom.map_page parent;
int _i = 0;
int step1;
int limit1;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 87;BA.debugLine="For i = 0 To coordLatList.Size-1";
if (true) break;

case 1:
//for
this.state = 4;
step1 = 1;
limit1 = (int) (parent._coordlatlist.getSize()-1);
_i = (int) (0) ;
this.state = 5;
if (true) break;

case 5:
//C
this.state = 4;
if ((step1 > 0 && _i <= limit1) || (step1 < 0 && _i >= limit1)) this.state = 3;
if (true) break;

case 6:
//C
this.state = 5;
_i = ((int)(0 + _i + step1)) ;
if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 88;BA.debugLine="Log(coordLatList.Get(i) &\",\" & coordLonList.Get(";
parent.__c.LogImpl("02031618",BA.ObjectToString(parent._coordlatlist.Get(_i))+","+BA.ObjectToString(parent._coordlonlist.Get(_i)),0);
 //BA.debugLineNum = 90;BA.debugLine="gmap.AddMarker3(coordLatList.Get(i), coordLonLis";
parent._gmap.AddMarker3((double)(BA.ObjectToNumber(parent._coordlatlist.Get(_i))),(double)(BA.ObjectToNumber(parent._coordlonlist.Get(_i))),"Center "+BA.NumberToString(_i),(android.graphics.Bitmap)(parent._setbitmapdensity(parent.__c.LoadBitmap(parent.__c.File.getDirAssets(),"mpin.png")).getObject()));
 //BA.debugLineNum = 91;BA.debugLine="Sleep(10)";
parent.__c.Sleep(ba,this,(int) (10));
this.state = 7;
return;
case 7:
//C
this.state = 6;
;
 if (true) break;
if (true) break;

case 4:
//C
this.state = -1;
;
 //BA.debugLineNum = 94;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
