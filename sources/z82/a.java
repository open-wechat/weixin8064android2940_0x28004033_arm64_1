package z82;

import ae2.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tme.karaoke.lib_singscore.IScoreResultCallback;
import com.tme.karaoke.lib_singscore.MIDIScoreResult;
import com.tme.karaoke.lib_singscore.ScoreResult;

/* loaded from: classes6.dex */
public final class a implements IScoreResultCallback {

    /* renamed from: a */
    public final /* synthetic */ l f442791a;

    /* renamed from: b */
    public final /* synthetic */ s f442792b;

    public a(l lVar, s sVar) {
        this.f442791a = lVar;
        this.f442792b = sVar;
    }

    @Override // com.tme.karaoke.lib_singscore.IScoreResultCallback
    public void scoreResultCallback(ScoreResult scoreResult, float f16) {
        MIDIScoreResult acfScoreResult;
        MIDIScoreResult pYinScoreResult;
        MIDIScoreResult acfScoreResult2;
        MIDIScoreResult pYinScoreResult2;
        l lVar = this.f442791a;
        lVar.getClass();
        StringBuilder sb6 = new StringBuilder("getScoreResult pYin: ");
        MIDIScoreResult acfScoreResult3 = null;
        sb6.append((scoreResult == null || (pYinScoreResult2 = scoreResult.getPYinScoreResult()) == null) ? null : Integer.valueOf(pYinScoreResult2.getTotalScore()));
        sb6.append(" acf: ");
        sb6.append((scoreResult == null || (acfScoreResult2 = scoreResult.getAcfScoreResult()) == null) ? null : Integer.valueOf(acfScoreResult2.getTotalScore()));
        m2.j(lVar.f442810a, sb6.toString(), null);
        if (((scoreResult == null || (pYinScoreResult = scoreResult.getPYinScoreResult()) == null) ? 0 : pYinScoreResult.getTotalScore()) > ((scoreResult == null || (acfScoreResult = scoreResult.getAcfScoreResult()) == null) ? 0 : acfScoreResult.getTotalScore())) {
            if (scoreResult != null) {
                acfScoreResult3 = scoreResult.getPYinScoreResult();
            }
        } else if (scoreResult != null) {
            acfScoreResult3 = scoreResult.getAcfScoreResult();
        }
        int score = acfScoreResult3 != null ? acfScoreResult3.getScore() : 0;
        int totalScore = acfScoreResult3 != null ? acfScoreResult3.getTotalScore() : 0;
        float sentenceIndex = totalScore / (scoreResult != null ? scoreResult.getSentenceIndex() : 1);
        y82.a aVar = lVar.f442811b;
        if (aVar != null) {
            aVar.b(this.f442792b.f2682a, score, totalScore, sentenceIndex, scoreResult != null ? scoreResult.getSentenceIndex() : 0, f16);
        }
    }
}
