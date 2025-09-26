package smarttac.pagescom;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class capitalletter extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new BA(_ba, this, htSubs, "smarttac.pagescom.capitalletter");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", smarttac.pagescom.capitalletter.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.collections.List _delimeters = null;
public anywheresoftware.b4a.objects.collections.List _exclude = null;
public String _romanregexall = "";
public String _romanregexnum = "";
public b4a.example.dateutils _dateutils = null;
public smarttac.pagescom.main _main = null;
public smarttac.pagescom.starter _starter = null;
public smarttac.pagescom.b4xpages _b4xpages = null;
public smarttac.pagescom.b4xcollections _b4xcollections = null;
public smarttac.pagescom.xuiviewsutils _xuiviewsutils = null;
public String  _class_globals() throws Exception{
 //BA.debugLineNum = 10;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 11;BA.debugLine="Private Delimeters,Exclude As List";
_delimeters = new anywheresoftware.b4a.objects.collections.List();
_exclude = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 12;BA.debugLine="Private RomanRegexALL As String = \"([ivxlcdm]*(?:";
_romanregexall = "([ivxlcdm]*(?:th|rd|\\b))*";
 //BA.debugLineNum = 13;BA.debugLine="Private RomanRegexNUM As String = \"[ivxlcdm]*\"";
_romanregexnum = "[ivxlcdm]*";
 //BA.debugLineNum = 14;BA.debugLine="End Sub";
return "";
}
public String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
innerInitialize(_ba);
 //BA.debugLineNum = 17;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 18;BA.debugLine="Delimeters.Initialize";
_delimeters.Initialize();
 //BA.debugLineNum = 19;BA.debugLine="Exclude.Initialize";
_exclude.Initialize();
 //BA.debugLineNum = 21;BA.debugLine="Delimeters.AddAll(Array As String(\"'\",\"Mc\",\"-\"))";
_delimeters.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"'","Mc","-"}));
 //BA.debugLineNum = 24;BA.debugLine="Exclude.AddAll(Array As String(\"van\",\"von\",\"de\"))";
_exclude.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"van","von","de"}));
 //BA.debugLineNum = 25;BA.debugLine="End Sub";
return "";
}
public String  _nametopropercase(String _name) throws Exception{
int _pos = 0;
String _result = "";
String[] _words = null;
int _i = 0;
String _word = "";
String _delim = "";
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _m = null;
String _w = "";
 //BA.debugLineNum = 26;BA.debugLine="Sub NameToProperCase(Name As String) As String";
 //BA.debugLineNum = 27;BA.debugLine="Try";
try { //BA.debugLineNum = 28;BA.debugLine="Dim Pos As Int";
_pos = 0;
 //BA.debugLineNum = 29;BA.debugLine="Dim Result As String";
_result = "";
 //BA.debugLineNum = 31;BA.debugLine="Name = Name.ToLowerCase";
_name = _name.toLowerCase();
 //BA.debugLineNum = 33;BA.debugLine="Do While Name.Contains(\"  \")";
while (_name.contains("  ")) {
 //BA.debugLineNum = 34;BA.debugLine="Name = Name.Replace(\"  \",\" \")";
_name = _name.replace("  "," ");
 }
;
 //BA.debugLineNum = 38;BA.debugLine="Dim Words() As String = Regex.Split(\" \",Name)";
_words = __c.Regex.Split(" ",_name);
 //BA.debugLineNum = 39;BA.debugLine="For i = 0 To Words.Length - 1";
{
final int step9 = 1;
final int limit9 = (int) (_words.length-1);
_i = (int) (0) ;
for (;_i <= limit9 ;_i = _i + step9 ) {
 //BA.debugLineNum = 40;BA.debugLine="Dim Word As String = Words(i)";
_word = _words[_i];
 //BA.debugLineNum = 42;BA.debugLine="If Exclude.IndexOf(Word) > -1 Then Continue";
if (_exclude.IndexOf((Object)(_word))>-1) { 
if (true) continue;};
 //BA.debugLineNum = 43;BA.debugLine="For Each Delim As String In Delimeters";
{
final anywheresoftware.b4a.BA.IterableList group12 = _delimeters;
final int groupLen12 = group12.getSize()
;int index12 = 0;
;
for (; index12 < groupLen12;index12++){
_delim = BA.ObjectToString(group12.Get(index12));
 //BA.debugLineNum = 45;BA.debugLine="Dim M As Matcher";
_m = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
 //BA.debugLineNum = 46;BA.debugLine="M = Regex.Matcher2(RomanRegexALL,Regex.CASE_INS";
_m = __c.Regex.Matcher2(_romanregexall,__c.Regex.CASE_INSENSITIVE,_word);
 //BA.debugLineNum = 47;BA.debugLine="If M.Find And M.Match <> \"\" Then";
if (_m.Find() && (_m.getMatch()).equals("") == false) { 
 //BA.debugLineNum = 49;BA.debugLine="M = Regex.Matcher2(RomanRegexNUM,Regex.CASE_IN";
_m = __c.Regex.Matcher2(_romanregexnum,__c.Regex.CASE_INSENSITIVE,_word);
 //BA.debugLineNum = 50;BA.debugLine="If M.Find And M.Match <> \"\" Then";
if (_m.Find() && (_m.getMatch()).equals("") == false) { 
 //BA.debugLineNum = 51;BA.debugLine="Dim W As String = M.Match.ToUpperCase";
_w = _m.getMatch().toUpperCase();
 //BA.debugLineNum = 53;BA.debugLine="W = W & Word.SubString(W.Length).ToLowerCase";
_w = _w+_word.substring(_w.length()).toLowerCase();
 //BA.debugLineNum = 54;BA.debugLine="Word = W";
_word = _w;
 //BA.debugLineNum = 55;BA.debugLine="Pos = Word.IndexOf(Delim)";
_pos = _word.indexOf(_delim);
 //BA.debugLineNum = 56;BA.debugLine="If Pos > -1 Then";
if (_pos>-1) { 
 //BA.debugLineNum = 57;BA.debugLine="If Word.Length > Pos + Delim.Length Then";
if (_word.length()>_pos+_delim.length()) { 
 //BA.debugLineNum = 58;BA.debugLine="Word = Word.SubString2(0,Pos + Delim.Length";
_word = _word.substring((int) (0),(int) (_pos+_delim.length()))+_word.substring((int) (_pos+_delim.length()),(int) (_pos+_delim.length()+1)).toUpperCase()+_word.substring((int) (_pos+_delim.length()+1)).toLowerCase();
 };
 };
 };
 }else {
 //BA.debugLineNum = 64;BA.debugLine="If Word.Length = 1 Then";
if (_word.length()==1) { 
 //BA.debugLineNum = 65;BA.debugLine="Word = Word.ToUpperCase";
_word = _word.toUpperCase();
 }else {
 //BA.debugLineNum = 68;BA.debugLine="Word = Word.SubString2(0,1).ToUpperCase & Wor";
_word = _word.substring((int) (0),(int) (1)).toUpperCase()+_word.substring((int) (1));
 //BA.debugLineNum = 69;BA.debugLine="Pos = Word.IndexOf(Delim)";
_pos = _word.indexOf(_delim);
 //BA.debugLineNum = 70;BA.debugLine="If Pos > -1 Then";
if (_pos>-1) { 
 //BA.debugLineNum = 71;BA.debugLine="If Word.Length > Pos + Delim.Length Then";
if (_word.length()>_pos+_delim.length()) { 
 //BA.debugLineNum = 72;BA.debugLine="Word = Word.SubString2(0,Pos + Delim.Length";
_word = _word.substring((int) (0),(int) (_pos+_delim.length()))+_word.substring((int) (_pos+_delim.length()),(int) (_pos+_delim.length()+1)).toUpperCase()+_word.substring((int) (_pos+_delim.length()+1)).toLowerCase();
 };
 };
 };
 };
 }
};
 //BA.debugLineNum = 78;BA.debugLine="Words(i) = Word";
_words[_i] = _word;
 }
};
 //BA.debugLineNum = 80;BA.debugLine="For i = 0 To Words.Length - 1";
{
final int step44 = 1;
final int limit44 = (int) (_words.length-1);
_i = (int) (0) ;
for (;_i <= limit44 ;_i = _i + step44 ) {
 //BA.debugLineNum = 81;BA.debugLine="Result = Result & Words(i)";
_result = _result+_words[_i];
 //BA.debugLineNum = 82;BA.debugLine="If i < Words.Length - 1 Then Result = Result & \"";
if (_i<_words.length-1) { 
_result = _result+" ";};
 }
};
 //BA.debugLineNum = 84;BA.debugLine="Return Result";
if (true) return _result;
 } 
       catch (Exception e50) {
			ba.setLastException(e50); //BA.debugLineNum = 86;BA.debugLine="Log(\"CAPS Error\")";
__c.LogImpl("24194364","CAPS Error",0);
 };
 //BA.debugLineNum = 88;BA.debugLine="End Sub";
return "";
}
public Object callSub(String sub, Object sender, Object[] args) throws Exception {
BA.senderHolder.set(sender);
return BA.SubDelegator.SubNotFound;
}
}
