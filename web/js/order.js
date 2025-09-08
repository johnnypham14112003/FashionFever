//--------------------------------  ADMIN MAIN LOAD  --------------------------------
document.addEventListener("DOMContentLoaded", function () {
    // default display tab 'add'
    showOrder('order-content','order');
});

//--------------------------------  ORDER PRODUCT  --------------------------------
//   
// Display order
function showOrder(tabName,liName) {
    activeLI(liName);
    // hide all order content
    var tabContents = document.getElementsByClassName('tab-content');
    for (var i = 0; i < tabContents.length; i++) {
        tabContents[i].classList.remove('active');
    }

    // show chosen order content
    var selectedTab = document.getElementById(tabName);
    selectedTab.classList.add('active');
}

function activeLI(liName){
    var tabs = document.getElementsByClassName('tab');
    for (var i = 0; i < tabs.length; i++) {
        tabs[i].classList.remove('active');
    }

    // show chosen order content
    var activedTab = document.getElementById(liName);
    activedTab.classList.add('active');
}