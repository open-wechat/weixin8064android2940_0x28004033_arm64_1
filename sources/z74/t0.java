package z74;

import android.media.AudioTrack;

/* loaded from: classes14.dex */
public final class t0 implements AudioTrack.OnPlaybackPositionUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f442550a;

    public t0(a1 a1Var) {
        this.f442550a = a1Var;
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onMarkerReached(AudioTrack track) {
        kotlin.jvm.internal.o.g(track, "track");
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onPeriodicNotification(AudioTrack track) {
        kotlin.jvm.internal.o.g(track, "track");
        a1 a1Var = this.f442550a;
        if (a1Var.f442401n || track.getPlaybackHeadPosition() < a1Var.f442409v) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new z0(a1Var), a1Var.f442413z);
    }
}
