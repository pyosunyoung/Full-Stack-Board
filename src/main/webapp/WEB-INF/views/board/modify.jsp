<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>


<%@include file="../includes/header.jsp"%>


<!-- Page Heading -->
<h1 class="h3 mb-2 text-gray-800">Modify</h1>
<p class="mb-4">DataTables is a third party plugin that is used to generate the demo table below.
    For more information about DataTables, please visit the <a target="_blank"
                                                               href="https://datatables.net">official DataTables documentation</a>.</p>

<!-- DataTales Example -->
<div class="card shadow mb-4">
    <div class="card-header py-3">
        <h6 class="m-0 font-weight-bold text-primary">DataTables Example</h6>
    </div>
    <div class="card-body">
        <form id="actionForm" action = "/board/modify" method="post">
        <div class="mb-3">
            <label for="exampleFormControlInput0" class="form-label">Bno</label>
            <input type="text" name="bno" value="<c:out value="${vo.bno}"/>" class="form-control" id="exampleFormControlInput0" placeholder="" readonly>
        </div>
        <div class="mb-3">
            <label for="exampleFormControlInput1" class="form-label">Title</label>
            <input type="text" name="title" class="form-control" id="exampleFormControlInput1" value="<c:out value="${vo.title}"/>" >
        </div>
        <div class="mb-3">
            <label for="exampleFormControlTextarea1" class="form-label">Content</label>
            <textarea class="form-control" name="content" id="exampleFormControlTextarea1" rows="3" ><c:out value="${vo.content}"/></textarea>
        </div>
        <div class="mb-3">
            <label for="exampleFormControlInput2" class="form-label">Writer</label>
            <input type="text" class="form-control" id="exampleFormControlInput2" value="<c:out value="${vo.writer}"/>" readonly>
        </div>
        <div class="mb-3">
            <label for="exampleFormControlInput3" class="form-label">RegDate</label>
            <input type="text" class="form-control" id="exampleFormControlInput3" value="<c:out value="${vo.regDate}"/>" readonly >
        </div>


        <div>
            <button type="submit" class="btn btn-info btnList">LIST</button>
            <button type="submit" class="btn btn-warning btnModify" style="margin-left: 5px">MODIFY</button>
            <button type="submit" class="btn btn-danger btnRemove">REMOVE</button>
        </div>
        </form>
    </div>

</div>

<%@include file="../includes/footer.jsp"%>

<script>

    const bno = '${vo.bno}'

    const actionForm = document.querySelector("#actionForm")

    document.querySelector(".btnList").addEventListener("click", (e)=>{
        window.location="/board/list"
    }, false) // false 버블링 false 캡쳐링 false

    document.querySelector(".btnModify").addEventListener("click", (e)=>{
        e.preventDefault() // 이벤트 막아줌?
        e.stopPropagation()// 모름

        actionForm.action = '/board/modify/' + bno;
        actionForm.method = 'post'
        actionForm.submit()

    }, false) // false 버블링 false 캡쳐링 false

    document.querySelector(".btnRemove").addEventListener("click", (e)=>{
        e.preventDefault() // 이벤트 막아줌?
        e.stopPropagation()// 모름

        actionForm.action = '/board/remove/' + bno;
        actionForm.method = 'post'
        actionForm.submit()

    }, false) // false 버블링 false 캡쳐링 false
</script>

<%@include file="../includes/end.jsp"%>