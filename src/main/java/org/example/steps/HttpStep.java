package steps;

import services.HttpService;

public class HttpStep implements steps.Step {


   HttpService httpService = new HttpService();
    @Override
    public void configure() {
        httpService.loadUsers();
    }
}
