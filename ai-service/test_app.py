from app import rank, RankRequest, Candidate

def test_relevant_item_first():
    request = RankRequest(query="steel reusable bottle", candidates=[
        Candidate(id=2,text="oak wooden chair"),
        Candidate(id=1,text="stainless steel reusable bottle"),
    ])
    result = rank(request)
    assert result["ids"] == [1,2]
    assert result["scores"][0] > result["scores"][1]

def test_empty_candidates():
    assert rank(RankRequest(query="bottle", candidates=[])) == {"ids":[],"scores":[]}

def test_empty_vocabulary():
    assert rank(RankRequest(query="the", candidates=[Candidate(id=1,text="and")]))["ids"] == [1]
