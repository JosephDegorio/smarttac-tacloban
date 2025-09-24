package smarttac.pagescom.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_createaccount{

public static void LS_general(anywheresoftware.b4a.BA ba, android.view.View parent, anywheresoftware.b4a.keywords.LayoutValues lv, java.util.Map props,
java.util.Map<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) throws Exception {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
//BA.debugLineNum = 2;BA.debugLine="AutoScaleAll"[CreateAccount/General script]
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
//BA.debugLineNum = 3;BA.debugLine="lbl.Top = 1dip"[CreateAccount/General script]
views.get("lbl").vw.setTop((int)((1d * scale)));
//BA.debugLineNum = 4;BA.debugLine="lbl.Left = 1dip"[CreateAccount/General script]
views.get("lbl").vw.setLeft((int)((1d * scale)));
//BA.debugLineNum = 5;BA.debugLine="lbl.Width = 100%x - 2dip"[CreateAccount/General script]
views.get("lbl").vw.setWidth((int)((100d / 100 * width)-(2d * scale)));
//BA.debugLineNum = 6;BA.debugLine="lbl.Height = 3%y"[CreateAccount/General script]
views.get("lbl").vw.setHeight((int)((3d / 100 * height)));
//BA.debugLineNum = 8;BA.debugLine="CLV1.Top = lbl.Bottom+2dip"[CreateAccount/General script]
views.get("clv1").vw.setTop((int)((views.get("lbl").vw.getTop() + views.get("lbl").vw.getHeight())+(2d * scale)));
//BA.debugLineNum = 9;BA.debugLine="CLV1.Left = 3%x"[CreateAccount/General script]
views.get("clv1").vw.setLeft((int)((3d / 100 * width)));
//BA.debugLineNum = 10;BA.debugLine="CLV1.Width = 100%x - 4%x"[CreateAccount/General script]
views.get("clv1").vw.setWidth((int)((100d / 100 * width)-(4d / 100 * width)));
//BA.debugLineNum = 11;BA.debugLine="CLV1.Height = 90%y"[CreateAccount/General script]
views.get("clv1").vw.setHeight((int)((90d / 100 * height)));

}
}