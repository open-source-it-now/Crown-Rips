.class public final Lh4/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh4/c$a;
    }
.end annotation


# static fields
.field public static final c:Lh4/c$a;


# instance fields
.field private final a:Lh4/d;

.field private final b:Lh4/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lh4/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lh4/c$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lh4/c;->c:Lh4/c$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lh4/d;Lh4/d;)V
    .locals 1

    .line 1
    const-string v0, "x"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "y"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lh4/c;->a:Lh4/d;

    .line 15
    .line 16
    iput-object p2, p0, Lh4/c;->b:Lh4/d;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Lh4/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/c;->a:Lh4/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lh4/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/c;->b:Lh4/d;

    .line 2
    .line 3
    return-object p0
.end method
