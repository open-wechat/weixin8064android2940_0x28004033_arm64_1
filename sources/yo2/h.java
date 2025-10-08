package yo2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import com.tencent.mm.plugin.finder.live.plugin.lq;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout;
import com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.List;
import org.json.JSONException;
import qb2.nc;
import wk5.i0;

/* loaded from: classes13.dex */
public final class h implements gw0.b {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveVoiceInputLayout f438199a;

    public h(FinderLiveVoiceInputLayout finderLiveVoiceInputLayout) {
        this.f438199a = finderLiveVoiceInputLayout;
    }

    @Override // gw0.b
    public void a(String[] lst, List voiceIdSet) {
        Editable text;
        kotlin.jvm.internal.o.g(lst, "lst");
        kotlin.jvm.internal.o.g(voiceIdSet, "voiceIdSet");
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = this.f438199a;
        e voiceDetectListener = finderLiveVoiceInputLayout.getVoiceDetectListener();
        kotlin.jvm.internal.o.d(voiceDetectListener);
        z zVar = (z) voiceDetectListener;
        if (lst.length > 0 && lst[0].length() > 0) {
            FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = zVar.f438219a;
            if (finderLiveVoiceInputPanel.f128579v) {
                finderLiveVoiceInputPanel.f128579v = false;
                MMEditText mMEditText = finderLiveVoiceInputPanel.f128572o;
                if (mMEditText != null && mMEditText.getText() != null) {
                    MMEditText mMEditText2 = finderLiveVoiceInputPanel.f128572o;
                    Editable text2 = mMEditText2 != null ? mMEditText2.getText() : null;
                    if (!(text2 == null || text2.length() == 0)) {
                        if (i0.n(finderLiveVoiceInputPanel.f128580w, "\u3002", true) || i0.n(finderLiveVoiceInputPanel.f128580w, ".", true)) {
                            MMEditText mMEditText3 = finderLiveVoiceInputPanel.f128572o;
                            int selectionStart = mMEditText3 != null ? mMEditText3.getSelectionStart() : 0;
                            MMEditText mMEditText4 = finderLiveVoiceInputPanel.f128572o;
                            if (selectionStart >= ((mMEditText4 == null || (text = mMEditText4.getText()) == null) ? 0 : text.length())) {
                                c cVar = finderLiveVoiceInputPanel.f128582y;
                                if (cVar != null) {
                                    MMEditText mMEditText5 = finderLiveVoiceInputPanel.f128572o;
                                    String text3 = finderLiveVoiceInputPanel.f128580w;
                                    kotlin.jvm.internal.o.g(text3, "text");
                                    cVar.c(mMEditText5, text3, true);
                                }
                                c cVar2 = finderLiveVoiceInputPanel.f128582y;
                                if (cVar2 != null) {
                                    cVar2.a(finderLiveVoiceInputPanel.f128572o);
                                }
                            }
                            finderLiveVoiceInputPanel.f128580w = "";
                        }
                        MMEditText mMEditText6 = finderLiveVoiceInputPanel.f128572o;
                        String strValueOf = String.valueOf(mMEditText6 != null ? mMEditText6.getText() : null);
                        m2.j(finderLiveVoiceInputPanel.f128564d, "addPunctuation msg = %s,msg.length() = %s", x8.G1(strValueOf), Integer.valueOf(strValueOf.length()));
                    }
                }
            }
            c cVar3 = finderLiveVoiceInputPanel.f128582y;
            if (cVar3 != null) {
                MMEditText mMEditText7 = finderLiveVoiceInputPanel.f128572o;
                String text4 = lst[0];
                kotlin.jvm.internal.o.g(text4, "text");
                cVar3.c(mMEditText7, text4, true);
            }
            MMEditText mMEditText8 = finderLiveVoiceInputPanel.f128572o;
            if (mMEditText8 != null) {
                mMEditText8.setCursorVisible(true);
            }
            MMEditText mMEditText9 = finderLiveVoiceInputPanel.f128572o;
            if (mMEditText9 != null) {
                mMEditText9.requestFocus();
            }
            x8.s0(finderLiveVoiceInputPanel.f128565e);
            if (!finderLiveVoiceInputPanel.f128577t && lst[0].length() != 0) {
                finderLiveVoiceInputPanel.f128577t = true;
                System.currentTimeMillis();
                System.currentTimeMillis();
            }
        }
        q3 mmHandler = finderLiveVoiceInputLayout.getMmHandler();
        kotlin.jvm.internal.o.d(mmHandler);
        mmHandler.removeMessages(0);
        finderLiveVoiceInputLayout.getMmHandler().sendEmptyMessageDelayed(0, finderLiveVoiceInputLayout.f128556r);
    }

    @Override // gw0.b
    public void b(List keywords) {
        kotlin.jvm.internal.o.g(keywords, "keywords");
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) throws JSONException {
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = this.f438199a;
        String str = finderLiveVoiceInputLayout.f128545d;
        q3 mmHandler = finderLiveVoiceInputLayout.getMmHandler();
        kotlin.jvm.internal.o.d(mmHandler);
        mmHandler.removeMessages(0);
        finderLiveVoiceInputLayout.getMmHandler().removeMessages(1);
        e voiceDetectListener = finderLiveVoiceInputLayout.getVoiceDetectListener();
        kotlin.jvm.internal.o.d(voiceDetectListener);
        FinderLiveVoiceInputPanel finderLiveVoiceInputPanel = ((z) voiceDetectListener).f438219a;
        m2.j(finderLiveVoiceInputPanel.f128564d, "VoiceDetectListener onDetectFinish  time %s", Long.valueOf(System.currentTimeMillis()));
        FinderLiveVoiceInputPanel.a(finderLiveVoiceInputPanel);
        c cVar = finderLiveVoiceInputPanel.f128582y;
        if (cVar != null) {
            cVar.b(finderLiveVoiceInputPanel.f128572o);
        }
        finderLiveVoiceInputPanel.e();
        Context context = finderLiveVoiceInputPanel.f128574q;
        if (context instanceof Activity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).getWindow().clearFlags(128);
        }
        r rVar = finderLiveVoiceInputPanel.f128571n;
        if (rVar != null) {
            ((lq) rVar).a(false);
        }
        MMEditText mMEditText = finderLiveVoiceInputPanel.f128572o;
        if (mMEditText != null) {
            mMEditText.setHint((CharSequence) null);
        }
        m2.j(finderLiveVoiceInputPanel.f128564d, "resumeMusic", null);
        ni0.s sVarQ0 = nc.f334681a.q0();
        if (sVarQ0 != null) {
            sVarQ0.a1(false);
        }
        finderLiveVoiceInputLayout.f(false);
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = this.f438199a;
        q3 mmHandler = finderLiveVoiceInputLayout.getMmHandler();
        kotlin.jvm.internal.o.d(mmHandler);
        mmHandler.removeMessages(0);
        finderLiveVoiceInputLayout.getMmHandler().removeMessages(1);
        Message message = new Message();
        Bundle bundle = new Bundle();
        bundle.putInt("localCode", i16);
        bundle.putInt("errType", i17);
        bundle.putInt("errCode", i18);
        message.setData(bundle);
        message.what = finderLiveVoiceInputLayout.f128549h;
        q3 callUiHandler = finderLiveVoiceInputLayout.getCallUiHandler();
        kotlin.jvm.internal.o.d(callUiHandler);
        callUiHandler.sendMessage(message);
    }

    @Override // gw0.b
    public void g() {
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = this.f438199a;
        String str = finderLiveVoiceInputLayout.f128545d;
        finderLiveVoiceInputLayout.getCurrentState();
        e4 amplitudeTimer = finderLiveVoiceInputLayout.getAmplitudeTimer();
        if (amplitudeTimer != null) {
            amplitudeTimer.d();
        }
        q3 callUiHandler = finderLiveVoiceInputLayout.getCallUiHandler();
        kotlin.jvm.internal.o.d(callUiHandler);
        finderLiveVoiceInputLayout.getClass();
        callUiHandler.sendEmptyMessage(0);
    }
}
