package smarttac.pagescom.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_mainpage2{

public static void LS_general(anywheresoftware.b4a.BA ba, android.view.View parent, anywheresoftware.b4a.keywords.LayoutValues lv, java.util.Map props,
java.util.Map<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) throws Exception {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("ivbuilding").vw.setTop((int)((14d / 100 * height)));
views.get("ivbuilding").vw.setLeft((int)((50d / 100 * width)-(11d / 100 * width)));
views.get("ivbuilding").vw.setWidth((int)((22d / 100 * width)));
views.get("ivbuilding").vw.setHeight((int)((views.get("ivbuilding").vw.getWidth())));
views.get("lbleboss").vw.setTop((int)((views.get("ivbuilding").vw.getTop() + views.get("ivbuilding").vw.getHeight())+(2d * scale)));
views.get("lbleboss").vw.setLeft((int)((15d / 100 * width)));
views.get("lbleboss").vw.setWidth((int)((100d / 100 * width)-(30d / 100 * width)));
//BA.debugLineNum = 11;BA.debugLine="lbleboss.Height = 4%y"[MainPage2/General script]
views.get("lbleboss").vw.setHeight((int)((4d / 100 * height)));
//BA.debugLineNum = 13;BA.debugLine="lblheader1.Top = lbleboss.Bottom"[MainPage2/General script]
views.get("lblheader1").vw.setTop((int)((views.get("lbleboss").vw.getTop() + views.get("lbleboss").vw.getHeight())));
//BA.debugLineNum = 14;BA.debugLine="lblheader1.Left = 15%x"[MainPage2/General script]
views.get("lblheader1").vw.setLeft((int)((15d / 100 * width)));
//BA.debugLineNum = 15;BA.debugLine="lblheader1.Width = 100%x - 30%x"[MainPage2/General script]
views.get("lblheader1").vw.setWidth((int)((100d / 100 * width)-(30d / 100 * width)));
//BA.debugLineNum = 16;BA.debugLine="lblheader1.Height = 3%y"[MainPage2/General script]
views.get("lblheader1").vw.setHeight((int)((3d / 100 * height)));
//BA.debugLineNum = 18;BA.debugLine="AS_TextFieldAdvanced_4.Top = lblheader1.Bottom+4%y"[MainPage2/General script]
views.get("as_textfieldadvanced_4").vw.setTop((int)((views.get("lblheader1").vw.getTop() + views.get("lblheader1").vw.getHeight())+(4d / 100 * height)));
//BA.debugLineNum = 19;BA.debugLine="AS_TextFieldAdvanced_4.Left = 5%x"[MainPage2/General script]
views.get("as_textfieldadvanced_4").vw.setLeft((int)((5d / 100 * width)));
//BA.debugLineNum = 20;BA.debugLine="AS_TextFieldAdvanced_4.Width = 100%x - 10%x"[MainPage2/General script]
views.get("as_textfieldadvanced_4").vw.setWidth((int)((100d / 100 * width)-(10d / 100 * width)));
//BA.debugLineNum = 21;BA.debugLine="AS_TextFieldAdvanced_4.Height = 6%y"[MainPage2/General script]
views.get("as_textfieldadvanced_4").vw.setHeight((int)((6d / 100 * height)));
//BA.debugLineNum = 23;BA.debugLine="AS_TextFieldAdvanced_5.Top = AS_TextFieldAdvanced_4.Bottom+1%y"[MainPage2/General script]
views.get("as_textfieldadvanced_5").vw.setTop((int)((views.get("as_textfieldadvanced_4").vw.getTop() + views.get("as_textfieldadvanced_4").vw.getHeight())+(1d / 100 * height)));
//BA.debugLineNum = 24;BA.debugLine="AS_TextFieldAdvanced_5.Left = 5%x"[MainPage2/General script]
views.get("as_textfieldadvanced_5").vw.setLeft((int)((5d / 100 * width)));
//BA.debugLineNum = 25;BA.debugLine="AS_TextFieldAdvanced_5.Width = 100%x - 10%x"[MainPage2/General script]
views.get("as_textfieldadvanced_5").vw.setWidth((int)((100d / 100 * width)-(10d / 100 * width)));
//BA.debugLineNum = 26;BA.debugLine="AS_TextFieldAdvanced_5.Height = 6%y"[MainPage2/General script]
views.get("as_textfieldadvanced_5").vw.setHeight((int)((6d / 100 * height)));
//BA.debugLineNum = 28;BA.debugLine="btnlogin.Top = AS_TextFieldAdvanced_5.Bottom+2%y"[MainPage2/General script]
views.get("btnlogin").vw.setTop((int)((views.get("as_textfieldadvanced_5").vw.getTop() + views.get("as_textfieldadvanced_5").vw.getHeight())+(2d / 100 * height)));
//BA.debugLineNum = 29;BA.debugLine="btnlogin.Left = 5%x"[MainPage2/General script]
views.get("btnlogin").vw.setLeft((int)((5d / 100 * width)));
//BA.debugLineNum = 30;BA.debugLine="btnlogin.Width = 100%x - 10%x"[MainPage2/General script]
views.get("btnlogin").vw.setWidth((int)((100d / 100 * width)-(10d / 100 * width)));
//BA.debugLineNum = 31;BA.debugLine="btnlogin.Height = 6%y"[MainPage2/General script]
views.get("btnlogin").vw.setHeight((int)((6d / 100 * height)));
//BA.debugLineNum = 33;BA.debugLine="lbl2.Top = btnlogin.Bottom+2%y"[MainPage2/General script]
views.get("lbl2").vw.setTop((int)((views.get("btnlogin").vw.getTop() + views.get("btnlogin").vw.getHeight())+(2d / 100 * height)));
//BA.debugLineNum = 34;BA.debugLine="lbl2.Left = 15%x"[MainPage2/General script]
views.get("lbl2").vw.setLeft((int)((15d / 100 * width)));
//BA.debugLineNum = 35;BA.debugLine="lbl2.Width = 43%x"[MainPage2/General script]
views.get("lbl2").vw.setWidth((int)((43d / 100 * width)));
//BA.debugLineNum = 36;BA.debugLine="lbl2.Height = 4%y"[MainPage2/General script]
views.get("lbl2").vw.setHeight((int)((4d / 100 * height)));
//BA.debugLineNum = 38;BA.debugLine="lbl3.Top = btnlogin.Bottom+2%y"[MainPage2/General script]
views.get("lbl3").vw.setTop((int)((views.get("btnlogin").vw.getTop() + views.get("btnlogin").vw.getHeight())+(2d / 100 * height)));
//BA.debugLineNum = 39;BA.debugLine="lbl3.Left = lbl2.Right-5dip"[MainPage2/General script]
views.get("lbl3").vw.setLeft((int)((views.get("lbl2").vw.getLeft() + views.get("lbl2").vw.getWidth())-(5d * scale)));
//BA.debugLineNum = 40;BA.debugLine="lbl3.Width = 30%x"[MainPage2/General script]
views.get("lbl3").vw.setWidth((int)((30d / 100 * width)));
//BA.debugLineNum = 41;BA.debugLine="lbl3.Height = 4%y"[MainPage2/General script]
views.get("lbl3").vw.setHeight((int)((4d / 100 * height)));
//BA.debugLineNum = 43;BA.debugLine="pnlbld.Top = lbl3.Bottom+11%y"[MainPage2/General script]
views.get("pnlbld").vw.setTop((int)((views.get("lbl3").vw.getTop() + views.get("lbl3").vw.getHeight())+(11d / 100 * height)));
//BA.debugLineNum = 44;BA.debugLine="pnlbld.Left = 0dip"[MainPage2/General script]
views.get("pnlbld").vw.setLeft((int)((0d * scale)));
//BA.debugLineNum = 45;BA.debugLine="pnlbld.Width = 100%x"[MainPage2/General script]
views.get("pnlbld").vw.setWidth((int)((100d / 100 * width)));
//BA.debugLineNum = 46;BA.debugLine="pnlbld.Height = 50%y"[MainPage2/General script]
views.get("pnlbld").vw.setHeight((int)((50d / 100 * height)));
//BA.debugLineNum = 48;BA.debugLine="imgbldg.Top = lbl3.Bottom+11%y"[MainPage2/General script]
views.get("imgbldg").vw.setTop((int)((views.get("lbl3").vw.getTop() + views.get("lbl3").vw.getHeight())+(11d / 100 * height)));
//BA.debugLineNum = 49;BA.debugLine="imgbldg.Left = 1%x"[MainPage2/General script]
views.get("imgbldg").vw.setLeft((int)((1d / 100 * width)));
//BA.debugLineNum = 50;BA.debugLine="imgbldg.Width = 100%x-2%x"[MainPage2/General script]
views.get("imgbldg").vw.setWidth((int)((100d / 100 * width)-(2d / 100 * width)));
//BA.debugLineNum = 51;BA.debugLine="imgbldg.Height = 16%y"[MainPage2/General script]
views.get("imgbldg").vw.setHeight((int)((16d / 100 * height)));
//BA.debugLineNum = 53;BA.debugLine="lbl4.Top = imgbldg.Bottom+1%y"[MainPage2/General script]
views.get("lbl4").vw.setTop((int)((views.get("imgbldg").vw.getTop() + views.get("imgbldg").vw.getHeight())+(1d / 100 * height)));
//BA.debugLineNum = 54;BA.debugLine="lbl4.Left = 10%x"[MainPage2/General script]
views.get("lbl4").vw.setLeft((int)((10d / 100 * width)));
//BA.debugLineNum = 55;BA.debugLine="lbl4.Width = 80%x"[MainPage2/General script]
views.get("lbl4").vw.setWidth((int)((80d / 100 * width)));
//BA.debugLineNum = 56;BA.debugLine="lbl4.Height = 2%y"[MainPage2/General script]
views.get("lbl4").vw.setHeight((int)((2d / 100 * height)));
//BA.debugLineNum = 58;BA.debugLine="lbl5.Top = lbl4.Bottom"[MainPage2/General script]
views.get("lbl5").vw.setTop((int)((views.get("lbl4").vw.getTop() + views.get("lbl4").vw.getHeight())));
//BA.debugLineNum = 59;BA.debugLine="lbl5.Left = 5%x"[MainPage2/General script]
views.get("lbl5").vw.setLeft((int)((5d / 100 * width)));
//BA.debugLineNum = 60;BA.debugLine="lbl5.Width = 90%x"[MainPage2/General script]
views.get("lbl5").vw.setWidth((int)((90d / 100 * width)));
//BA.debugLineNum = 61;BA.debugLine="lbl5.Height = 2%y"[MainPage2/General script]
views.get("lbl5").vw.setHeight((int)((2d / 100 * height)));

}
}