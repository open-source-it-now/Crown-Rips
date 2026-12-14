.class public abstract LV7/w;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV7/w$a;,
        LV7/w$b;,
        LV7/w$c;
    }
.end annotation


# static fields
.field public static final b:LV7/w$a;


# instance fields
.field private final a:LV7/v;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LV7/w$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LV7/w$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LV7/w;->b:LV7/w$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(LV7/v;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV7/w;->a:LV7/v;

    return-void
.end method

.method public synthetic constructor <init>(LV7/v;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LV7/w;-><init>(LV7/v;)V

    return-void
.end method


# virtual methods
.method public final a()LV7/v;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/w;->a:LV7/v;

    .line 2
    .line 3
    return-object p0
.end method
