.class public abstract LJ9/A;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LJ9/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ9/A$a;,
        LJ9/A$b;,
        LJ9/A$c;,
        LJ9/A$d;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ9/A;->a:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJ9/A;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a(LL8/z;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LJ9/f$a;->a(LJ9/f;LL8/z;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LJ9/A;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
