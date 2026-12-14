.class public abstract LV7/p$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV7/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV7/p$c$a;,
        LV7/p$c$b;,
        LV7/p$c$c;,
        LV7/p$c$d;
    }
.end annotation


# instance fields
.field private final a:LV7/p$c$c;


# direct methods
.method private constructor <init>(LV7/p$c$c;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV7/p$c;->a:LV7/p$c$c;

    return-void
.end method

.method public synthetic constructor <init>(LV7/p$c$c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LV7/p$c;-><init>(LV7/p$c$c;)V

    return-void
.end method
