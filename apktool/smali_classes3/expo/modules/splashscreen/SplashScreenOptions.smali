.class public final Lexpo/modules/splashscreen/SplashScreenOptions;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk7/e;
.implements Lh8/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/splashscreen/SplashScreenOptions$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\t\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0016B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R \u0010\t\u001a\u00020\u00088\u0006X\u0087D\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\n\u0012\u0004\u0008\r\u0010\u0004\u001a\u0004\u0008\u000b\u0010\u000cR(\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000f\u0010\u0010\u0012\u0004\u0008\u0015\u0010\u0004\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0017"
    }
    d2 = {
        "Lexpo/modules/splashscreen/SplashScreenOptions;",
        "Lk7/e;",
        "Lh8/l;",
        "<init>",
        "()V",
        "Lh8/k;",
        "getIntrospectionData",
        "()Lh8/k;",
        "",
        "duration",
        "J",
        "getDuration",
        "()J",
        "getDuration$annotations",
        "",
        "fade",
        "Z",
        "getFade",
        "()Z",
        "setFade",
        "(Z)V",
        "getFade$annotations",
        "a",
        "expo-splash-screen_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public duration:J

.field public fade:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x190

    .line 5
    .line 6
    iput-wide v0, p0, Lexpo/modules/splashscreen/SplashScreenOptions;->duration:J

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lexpo/modules/splashscreen/SplashScreenOptions;->fade:Z

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic getDuration$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getFade$annotations()V
    .locals 0
    .annotation runtime Lk7/a;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final getDuration()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lexpo/modules/splashscreen/SplashScreenOptions;->duration:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getFade()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lexpo/modules/splashscreen/SplashScreenOptions;->fade:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIntrospectionData()Lh8/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh8/k;"
        }
    .end annotation

    .line 1
    sget-object p0, Lexpo/modules/splashscreen/SplashScreenOptions$a;->b:Lh8/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setFade(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lexpo/modules/splashscreen/SplashScreenOptions;->fade:Z

    .line 2
    .line 3
    return-void
.end method
