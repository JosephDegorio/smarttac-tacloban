package smarttac.pagescom;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class gradientmaker extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "smarttac.pagescom.gradientmaker");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", smarttac.pagescom.gradientmaker.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public b4a.example.dateutils _dateutils = null;
public smarttac.pagescom.main _main = null;
public smarttac.pagescom.starter _starter = null;
public smarttac.pagescom.b4xpages _b4xpages = null;
public smarttac.pagescom.b4xcollections _b4xcollections = null;
public smarttac.pagescom.xuiviewsutils _xuiviewsutils = null;
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 5;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 8;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 20;BA.debugLine="End Sub";
return "";
}
public String  _setgradient(anywheresoftware.b4a.objects.B4XViewWrapper _view,String _orientation,anywheresoftware.b4a.objects.collections.List _colors_) throws Exception{
anywheresoftware.b4a.objects.drawable.GradientDrawable _gd = null;
int[] _cc = null;
int _i = 0;
 //BA.debugLineNum = 22;BA.debugLine="Public Sub SetGradient(View As B4XView, Orientatio";
 //BA.debugLineNum = 27;BA.debugLine="Dim gd As GradientDrawable";
_gd = new anywheresoftware.b4a.objects.drawable.GradientDrawable();
 //BA.debugLineNum = 28;BA.debugLine="Dim cc(Colors_.Size) As Int";
_cc = new int[_colors_.getSize()];
;
 //BA.debugLineNum = 29;BA.debugLine="For i = 0 To Colors_.Size - 1";
{
final int step3 = 1;
final int limit3 = (int) (_colors_.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 30;BA.debugLine="cc(i) = Colors_.Get(i)";
_cc[_i] = (int)(BA.ObjectToNumber(_colors_.Get(_i)));
 }
};
 //BA.debugLineNum = 32;BA.debugLine="gd.Initialize(Orientation, cc)";
_gd.Initialize(BA.getEnumFromString(android.graphics.drawable.GradientDrawable.Orientation.class,_orientation),_cc);
 //BA.debugLineNum = 33;BA.debugLine="View.As(View).Background = gd";
((anywheresoftware.b4a.objects.ConcreteViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.ConcreteViewWrapper(), (android.view.View)(_view.getObject()))).setBackground((android.graphics.drawable.Drawable)(_gd.getObject()));
 //BA.debugLineNum = 52;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
