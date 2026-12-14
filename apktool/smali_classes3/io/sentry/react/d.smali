.class public final synthetic Lio/sentry/react/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/w3$c;


# instance fields
.field public final synthetic a:Lio/sentry/react/n;

.field public final synthetic b:Lio/sentry/android/core/SentryAndroidOptions;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/react/n;Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/react/d;->a:Lio/sentry/react/n;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/react/d;->b:Lio/sentry/android/core/SentryAndroidOptions;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/V2;Lio/sentry/H;)Lio/sentry/V2;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/react/d;->a:Lio/sentry/react/n;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/react/d;->b:Lio/sentry/android/core/SentryAndroidOptions;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2}, Lio/sentry/react/n;->b(Lio/sentry/react/n;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/V2;Lio/sentry/H;)Lio/sentry/V2;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
