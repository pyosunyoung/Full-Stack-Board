<%--
  Created by IntelliJ IDEA.
  User: A
  Date: 25. 8. 28.
  Time: 오후 2:45
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>


<%@include file="../includes/header.jsp"%>

<%--                <!-- Page Heading -->--%>
<%--                <div class="d-sm-flex align-items-center justify-content-between mb-4">--%>
<%--                    <h1 class="h3 mb-0 text-gray-800">Dashboard</h1>--%>
<%--                    <a href="#" class="d-none d-sm-inline-block btn btn-sm btn-primary shadow-sm"><i--%>
<%--                            class="fas fa-download fa-sm text-white-50"></i> Generate Report</a>--%>
<%--                </div>--%>

<%--                <!-- Content Row row 화면 구성요소-->--%>
<%--                <div class="row">--%>

<%--                </div>--%>
<!-- Page Heading -->
<h1 class="h3 mb-2 text-gray-800">Tables</h1>
<p class="mb-4">DataTables is a third party plugin that is used to generate the demo table below.
    For more information about DataTables, please visit the <a target="_blank"
                                                               href="https://datatables.net">official DataTables documentation</a>.</p>

<!-- DataTales Example -->
<div class="card shadow mb-4">
    <div class="card-header py-3">
        <h6 class="m-0 font-weight-bold text-primary">DataTables Example</h6>
    </div>
    <div class="card-body">
        <div class="table-responsive">
            <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                ${pageMaker}
                <thead>
                <tr>
                    <th>Bno</th>
                    <th>Title</th>
                    <th>Writer</th>
                    <th>RegDate</th>
                    <th>UpdateDate</th>

                </tr>
                </thead>

                <tbody class="tbody">
                <%-- 변수는 board, data가 뭐냐 list다.--%>
                <c:forEach var="board" items="${list}">
                    <tr data-bno="${board.bno}">
                        <td><c:out value="${board.bno}"/></td>
                        <td><c:out value="${board.title}"/></td>
                        <td><c:out value="${board.writer}"/></td>
                        <td><c:out value="${board.regDate}"/></td>
                        <td><c:out value="${board.updateDate}"/> date</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
            <div >
                <ul class="pagination" style="justify-content: center">
                    <c:if test="${pageMaker.prev}">
                    <li class="page-item disabled">
                        <a class="page-link" href="${pageMaker.startPage - 1}" tabindex="-1">Previous</a>
                    </li>
                    </c:if>
                    <c:forEach begin="${pageMaker.startPage}" end="${pageMaker.endPage}" var="num">
                    <li class="page-item ${cri.pageNum == num ? 'active':''}" aria-current="page">
                        <a class="page-link" href="${num}">${num}</a>
                    </li>
                    </c:forEach>
<%--                    active설정 시 색깔 바뀜. 현재 해당 페이지.색깔 활성화 var는 변수 설정임 num 값 가져옴--%>
                    <c:if test="${pageMaker.next}">
                    <li class="page-item">
                        <a class="page-link" href="${pageMaker.endPage - 1}">Next</a>
                    </li>
                    </c:if>
                </ul>
            </div>
        </div>
    </div>
</div>

<div id="myModal" class="modal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Modal title</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <p>Modal body text goes here.</p>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                <button type="button" class="btn btn-primary">Save changes</button>
            </div>
        </div>
    </div>
</div>


<%@include file="../includes/footer.jsp"%>

<script>
    const result = '${result}'

    const myModal = new bootstrap.Modal(document.getElementById('myModal'))
    console.log(myModal)

    if(result){
        myModal.show();
    }

    document.querySelector(".tbody").addEventListener("click", (e) => {
        const target = e.target.closest("tr") // 가장 가까운 계층 찾아줌  tr태그를 찾아줌 원래는 td태그였는데 => tr태그로 춫력됨.
        const bno = target.dataset.bno // 위에서 설정한 data-bno(이거 커스텀임?) 가져오려면 어케해야하지>? 구글링 ㄱ

        window.location=`/board/read/\${bno}` // js에서 백틱은 달러{bno}하면 적용안됨 \앞에 붙여야함.

    }, false)

    document.querySelector(".pagination").addEventListener("click", (e)=>{
        e.preventDefault()//a태그는 기본 동작이 있어서 그걸 못하게
        const target = e.target
        // console.log(target);

        const targetPage = target.getAttribute("href") // href속성값을 가져와라 아까 설정해놓은거
        console.log(targetPage);

        window.location=`/board/list?pageNum=\${targetPage}`

    }, false) //캡쳐링은 안하고 버블링만 하겠다.

</script>

<%@include file="../includes/end.jsp"%>


