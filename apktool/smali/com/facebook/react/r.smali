.class public final synthetic Lcom/facebook/react/r;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/bridge/Callback;


# instance fields
.field public final synthetic a:Lcom/facebook/react/s;

.field public final synthetic b:I

.field public final synthetic c:[Ljava/lang/String;

.field public final synthetic d:[I


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/s;I[Ljava/lang/String;[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/react/r;->a:Lcom/facebook/react/s;

    .line 5
    .line 6
    iput p2, p0, Lcom/facebook/react/r;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/facebook/react/r;->c:[Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/facebook/react/r;->d:[I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke([Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/r;->a:Lcom/facebook/react/s;

    .line 2
    .line 3
    iget v1, p0, Lcom/facebook/react/r;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/facebook/react/r;->c:[Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/facebook/react/r;->d:[I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0, p1}, Lcom/facebook/react/s;->b(Lcom/facebook/react/s;I[Ljava/lang/String;[I[Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
