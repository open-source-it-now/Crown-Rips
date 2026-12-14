.class public final Ld9/v$a$a;
.super Ld9/v$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld9/v$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Ld9/x;

.field private final b:[B


# direct methods
.method public constructor <init>(Ld9/x;[B)V
    .locals 1

    const-string v0, "kotlinJvmBinaryClass"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Ld9/v$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Ld9/v$a$a;->a:Ld9/x;

    iput-object p2, p0, Ld9/v$a$a;->b:[B

    return-void
.end method

.method public synthetic constructor <init>(Ld9/x;[BILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Ld9/v$a$a;-><init>(Ld9/x;[B)V

    return-void
.end method


# virtual methods
.method public final b()Ld9/x;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/v$a$a;->a:Ld9/x;

    .line 2
    .line 3
    return-object p0
.end method
