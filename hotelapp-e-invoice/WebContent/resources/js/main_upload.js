$(document).ready(function () {

    $("#fileSubmit").click(function (event) {

        fire_ajax_submit();

    });

});

function fire_ajax_submit() {

	var baseURL=$('#contextPathHolder').attr('data-contextPath');
	
	var formData = new FormData();
    formData.append('file', $('input[type=file]')[0].files[0]);
    console.log("form data " + formData);
    $.ajax({
        url : baseURL+'/theurl',
        data : formData,
        processData : false,
        contentType : false,
        type : 'POST',
        success : function(data) {
            alert(data);
        },
        error : function(err) {
            alert(err);
        }
    });

}