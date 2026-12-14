.class public abstract Lcom/google/protobuf/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/google/protobuf/D;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/a$a;
    }
.end annotation


# instance fields
.field protected a:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/protobuf/a;->a:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method c()Lcom/google/protobuf/X;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/X;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/X;-><init>(Lcom/google/protobuf/D;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
