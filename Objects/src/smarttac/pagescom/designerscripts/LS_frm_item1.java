package smarttac.pagescom.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_frm_item1{

public static void LS_general(anywheresoftware.b4a.BA ba, android.view.View parent, anywheresoftware.b4a.keywords.LayoutValues lv, java.util.Map props,
java.util.Map<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) throws Exception {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("pnlcard1").vw.setTop((int)((0d * scale)));
views.get("pnlcard1").vw.setLeft((int)((1d / 100 * width)));
views.get("pnlcard1").vw.setWidth((int)((95d / 100 * width)));
views.get("pnlcard1").vw.setHeight((int)((90d / 100 * height)));
views.get("lblcard1").vw.setTop((int)((10d * scale)));
views.get("lblcard1").vw.setLeft((int)((10d * scale)));
views.get("lblcard1").vw.setWidth((int)((15.5d / 100 * width)));
//BA.debugLineNum = 12;BA.debugLine="lblcard1.Height = 16%y"[frm_Item1/General script]
views.get("lblcard1").vw.setHeight((int)((16d / 100 * height)));
//BA.debugLineNum = 14;BA.debugLine="lbl1card.Top = lblcard1.Bottom+2dip"[frm_Item1/General script]
views.get("lbl1card").vw.setTop((int)((views.get("lblcard1").vw.getTop() + views.get("lblcard1").vw.getHeight())+(2d * scale)));
//BA.debugLineNum = 15;BA.debugLine="lbl1card.Left = 6dip"[frm_Item1/General script]
views.get("lbl1card").vw.setLeft((int)((6d * scale)));
//BA.debugLineNum = 16;BA.debugLine="lbl1card.Width = 75%x"[frm_Item1/General script]
views.get("lbl1card").vw.setWidth((int)((75d / 100 * width)));
//BA.debugLineNum = 17;BA.debugLine="lbl1card.Height = 11%y"[frm_Item1/General script]
views.get("lbl1card").vw.setHeight((int)((11d / 100 * height)));
//BA.debugLineNum = 19;BA.debugLine="lbl2card.Top = lbl1card.Bottom+2dip"[frm_Item1/General script]
views.get("lbl2card").vw.setTop((int)((views.get("lbl1card").vw.getTop() + views.get("lbl1card").vw.getHeight())+(2d * scale)));
//BA.debugLineNum = 20;BA.debugLine="lbl2card.Left = 6dip"[frm_Item1/General script]
views.get("lbl2card").vw.setLeft((int)((6d * scale)));
//BA.debugLineNum = 21;BA.debugLine="lbl2card.Width = 75%x"[frm_Item1/General script]
views.get("lbl2card").vw.setWidth((int)((75d / 100 * width)));
//BA.debugLineNum = 22;BA.debugLine="lbl2card.Height = 10%y"[frm_Item1/General script]
views.get("lbl2card").vw.setHeight((int)((10d / 100 * height)));
//BA.debugLineNum = 24;BA.debugLine="btncard1.Top = lbl2card.Bottom+5%y"[frm_Item1/General script]
views.get("btncard1").vw.setTop((int)((views.get("lbl2card").vw.getTop() + views.get("lbl2card").vw.getHeight())+(5d / 100 * height)));
//BA.debugLineNum = 25;BA.debugLine="btncard1.Left = 2%x"[frm_Item1/General script]
views.get("btncard1").vw.setLeft((int)((2d / 100 * width)));
//BA.debugLineNum = 26;BA.debugLine="btncard1.Width = 40%x"[frm_Item1/General script]
views.get("btncard1").vw.setWidth((int)((40d / 100 * width)));
//BA.debugLineNum = 27;BA.debugLine="btncard1.Height = 24%y"[frm_Item1/General script]
views.get("btncard1").vw.setHeight((int)((24d / 100 * height)));

}
}