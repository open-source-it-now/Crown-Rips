.class public final Ld9/k$a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld9/k$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Ld9/k;

.field private final b:Ld9/n;


# direct methods
.method public constructor <init>(Ld9/k;Ld9/n;)V
    .locals 1

    .line 1
    const-string v0, "deserializationComponentsForJava"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "deserializedDescriptorResolver"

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
    iput-object p1, p0, Ld9/k$a$a;->a:Ld9/k;

    .line 15
    .line 16
    iput-object p2, p0, Ld9/k$a$a;->b:Ld9/n;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Ld9/k;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/k$a$a;->a:Ld9/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Ld9/n;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/k$a$a;->b:Ld9/n;

    .line 2
    .line 3
    return-object p0
.end method
