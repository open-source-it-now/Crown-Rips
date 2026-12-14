.class public final synthetic LK/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/window/SplashScreen$OnExitAnimationListener;


# instance fields
.field public final synthetic a:LK/g$c;

.field public final synthetic b:LK/g$e;


# direct methods
.method public synthetic constructor <init>(LK/g$c;LK/g$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK/n;->a:LK/g$c;

    .line 5
    .line 6
    iput-object p2, p0, LK/n;->b:LK/g$e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onSplashScreenExit(Landroid/window/SplashScreenView;)V
    .locals 1

    .line 1
    iget-object v0, p0, LK/n;->a:LK/g$c;

    .line 2
    .line 3
    iget-object p0, p0, LK/n;->b:LK/g$e;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, LK/g$c;->m(LK/g$c;LK/g$e;Landroid/window/SplashScreenView;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
