.class LC9/o;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LC9/p$a;

.field private final b:LC9/p;


# direct methods
.method public constructor <init>(LC9/p$a;LC9/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC9/o;->a:LC9/p$a;

    .line 5
    .line 6
    iput-object p2, p0, LC9/o;->b:LC9/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LC9/o;->a:LC9/p$a;

    .line 2
    .line 3
    iget-object p0, p0, LC9/o;->b:LC9/p;

    .line 4
    .line 5
    invoke-static {v0, p0}, LC9/p$a;->c(LC9/p$a;LC9/p;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
