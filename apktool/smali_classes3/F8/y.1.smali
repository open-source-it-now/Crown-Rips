.class LF8/y;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LL8/b;

.field private final b:I


# direct methods
.method public constructor <init>(LL8/b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF8/y;->a:LL8/b;

    .line 5
    .line 6
    iput p2, p0, LF8/y;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LF8/y;->a:LL8/b;

    .line 2
    .line 3
    iget p0, p0, LF8/y;->b:I

    .line 4
    .line 5
    invoke-static {v0, p0}, LF8/A;->K(LL8/b;I)LL8/W;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
